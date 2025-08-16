package com.example.documentmanager.service;

import com.example.documentmanager.model.Document;
import com.example.documentmanager.repository.DocumentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class DocumentService {
    
    @Autowired
    private DocumentRepository documentRepository;
    
    @Value("${app.upload.dir:${user.home}/documents}")
    private String uploadDir;
    
    public List<Document> getAllDocuments() {
        return documentRepository.findAll();
    }
    
    public List<Document> getDocumentsByUser(String username) {
        return documentRepository.findByCreatedByOrderByCreatedDateDesc(username);
    }
    
    public Optional<Document> getDocumentById(Long id) {
        return documentRepository.findById(id);
    }
    
    public List<Document> searchDocuments(String username, String searchTerm) {
        return documentRepository.searchDocuments(username, searchTerm);
    }
    
    public Document saveDocument(String name, String description, String username, MultipartFile file) throws IOException {
        // Create upload directory if it doesn't exist
        createUploadDirectoryIfNotExists();
        
        // Generate unique filename
        String originalFilename = file.getOriginalFilename();
        String fileExtension = "";
        if (originalFilename != null && originalFilename.contains(".")) {
            fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
        }
        String uniqueFilename = UUID.randomUUID().toString() + fileExtension;
        
        // Save file to disk
        Path uploadPath = Paths.get(uploadDir);
        Path filePath = uploadPath.resolve(uniqueFilename);
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
        
        // Create and save document entity
        Document document = new Document();
        document.setName(name);
        document.setDescription(description);
        document.setFileName(originalFilename);
        document.setFilePath(filePath.toString());
        document.setFileSize(file.getSize());
        document.setContentType(file.getContentType());
        document.setCreatedBy(username);
        document.setCreatedDate(LocalDateTime.now());
        document.setModifiedDate(LocalDateTime.now());
        
        return documentRepository.save(document);
    }
    
    public Document updateDocument(Long id, String name, String description) {
        Optional<Document> documentOpt = documentRepository.findById(id);
        if (documentOpt.isPresent()) {
            Document document = documentOpt.get();
            document.setName(name);
            document.setDescription(description);
            document.setModifiedDate(LocalDateTime.now());
            return documentRepository.save(document);
        }
        throw new RuntimeException("Document not found with id: " + id);
    }
    
    public void deleteDocument(Long id) throws IOException {
        Optional<Document> documentOpt = documentRepository.findById(id);
        if (documentOpt.isPresent()) {
            Document document = documentOpt.get();
            
            // Delete file from disk
            if (document.getFilePath() != null) {
                Path filePath = Paths.get(document.getFilePath());
                Files.deleteIfExists(filePath);
            }
            
            // Delete from database
            documentRepository.deleteById(id);
        } else {
            throw new RuntimeException("Document not found with id: " + id);
        }
    }
    
    public byte[] getFileContent(Long id) throws IOException {
        Optional<Document> documentOpt = documentRepository.findById(id);
        if (documentOpt.isPresent()) {
            Document document = documentOpt.get();
            Path filePath = Paths.get(document.getFilePath());
            return Files.readAllBytes(filePath);
        }
        throw new RuntimeException("Document not found with id: " + id);
    }
    
    public long getDocumentCount(String username) {
        return documentRepository.countByCreatedBy(username);
    }
    
    public long getTotalFileSize(String username) {
        return documentRepository.getTotalFileSizeByCreatedBy(username);
    }
    
    private void createUploadDirectoryIfNotExists() throws IOException {
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }
    }
}
