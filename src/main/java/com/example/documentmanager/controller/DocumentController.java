package com.example.documentmanager.controller;

import com.example.documentmanager.model.Document;
import com.example.documentmanager.service.DocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Controller
public class DocumentController {
    
    @Autowired
    private DocumentService documentService;
    
    @GetMapping("/")
    public String home(Model model) {
        // Get current authenticated user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUser = authentication.getName();
        model.addAttribute("currentUser", currentUser);
        
        List<Document> documents = documentService.getDocumentsByUser(currentUser);
        long documentCount = documentService.getDocumentCount(currentUser);
        long totalSize = documentService.getTotalFileSize(currentUser);
        
        model.addAttribute("documents", documents);
        model.addAttribute("documentCount", documentCount);
        model.addAttribute("totalSize", formatFileSize(totalSize));
        model.addAttribute("currentUser", currentUser);
        
        return "index";
    }
    
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("document", new Document());
        return "add-document";
    }
    
    @PostMapping("/add")
    public String addDocument(@RequestParam("name") String name,
                             @RequestParam("description") String description,
                             @RequestParam("file") MultipartFile file,
                             RedirectAttributes redirectAttributes) {
        
        try {
            if (file.isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Please select a file to upload");
                return "redirect:/add";
            }
            
            // Get current authenticated user
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String currentUser = authentication.getName();
            
            documentService.saveDocument(name, description, currentUser, file);
            redirectAttributes.addFlashAttribute("success", "Document uploaded successfully!");
            
        } catch (IOException e) {
            redirectAttributes.addFlashAttribute("error", "Failed to upload document: " + e.getMessage());
            return "redirect:/add";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "An error occurred: " + e.getMessage());
            return "redirect:/add";
        }
        
        return "redirect:/";
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Optional<Document> document = documentService.getDocumentById(id);
        if (document.isPresent()) {
            model.addAttribute("document", document.get());
            return "edit-document";
        } else {
            return "redirect:/?error=Document not found";
        }
    }
    
    @PostMapping("/edit/{id}")
    public String updateDocument(@PathVariable Long id,
                                @RequestParam("name") String name,
                                @RequestParam("description") String description,
                                RedirectAttributes redirectAttributes) {
        try {
            documentService.updateDocument(id, name, description);
            redirectAttributes.addFlashAttribute("success", "Document updated successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to update document: " + e.getMessage());
        }
        
        return "redirect:/";
    }
    
    @PostMapping("/delete/{id}")
    public String deleteDocument(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            documentService.deleteDocument(id);
            redirectAttributes.addFlashAttribute("success", "Document deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to delete document: " + e.getMessage());
        }
        
        return "redirect:/";
    }
    
    @GetMapping("/download/{id}")
    public ResponseEntity<ByteArrayResource> downloadDocument(@PathVariable Long id) {
        try {
            Optional<Document> documentOpt = documentService.getDocumentById(id);
            if (documentOpt.isPresent()) {
                Document document = documentOpt.get();
                byte[] fileContent = documentService.getFileContent(id);
                
                ByteArrayResource resource = new ByteArrayResource(fileContent);
                
                return ResponseEntity.ok()
                        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + document.getFileName() + "\"")
                        .contentType(MediaType.parseMediaType(document.getContentType() != null ? document.getContentType() : "application/octet-stream"))
                        .contentLength(fileContent.length)
                        .body(resource);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
    
    @GetMapping("/search")
    public String searchDocuments(@RequestParam("query") String query, Model model) {
        // Get current authenticated user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUser = authentication.getName();
        
        List<Document> documents = documentService.searchDocuments(currentUser, query);
        long documentCount = documentService.getDocumentCount(currentUser);
        long totalSize = documentService.getTotalFileSize(currentUser);
        
        model.addAttribute("documents", documents);
        model.addAttribute("documentCount", documentCount);
        model.addAttribute("totalSize", formatFileSize(totalSize));
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("searchQuery", query);
        
        return "index";
    }
    
    private String formatFileSize(long size) {
        if (size < 1024) {
            return size + " B";
        } else if (size < 1024 * 1024) {
            return String.format("%.2f KB", size / 1024.0);
        } else if (size < 1024 * 1024 * 1024) {
            return String.format("%.2f MB", size / (1024.0 * 1024.0));
        } else {
            return String.format("%.2f GB", size / (1024.0 * 1024.0 * 1024.0));
        }
    }
}
