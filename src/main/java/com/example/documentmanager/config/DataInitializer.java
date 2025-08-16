package com.example.documentmanager.config;

import com.example.documentmanager.model.Document;
import com.example.documentmanager.model.User;
import com.example.documentmanager.repository.DocumentRepository;
import com.example.documentmanager.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private DocumentRepository documentRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Create sample users if the database is empty
        if (userRepository.count() == 0) {
            System.out.println("Initializing sample user data...");
            
            User demoUser = new User();
            demoUser.setUsername("demo");
            demoUser.setEmail("demo@example.com");
            demoUser.setPassword(passwordEncoder.encode("demo123"));
            demoUser.setFirstName("Demo");
            demoUser.setLastName("User");
            demoUser.setEnabled(true);
            
            User adminUser = new User();
            adminUser.setUsername("admin");
            adminUser.setEmail("admin@example.com");
            adminUser.setPassword(passwordEncoder.encode("admin123"));
            adminUser.setFirstName("Admin");
            adminUser.setLastName("User");
            adminUser.setEnabled(true);
            
            userRepository.save(demoUser);
            userRepository.save(adminUser);
            
            System.out.println("Sample user data initialized successfully!");
            System.out.println("Demo User - Username: demo, Password: demo123");
            System.out.println("Admin User - Username: admin, Password: admin123");
        }
        
        // Add some sample documents if the database is empty
        if (documentRepository.count() == 0) {
            System.out.println("Initializing sample document data...");
            
            Document doc1 = new Document();
            doc1.setName("Welcome Guide");
            doc1.setDescription("A comprehensive guide to using the Document Manager application");
            doc1.setFileName("welcome_guide.pdf");
            doc1.setFilePath("/sample/welcome_guide.pdf");
            doc1.setFileSize(1024L * 500); // 500KB
            doc1.setContentType("application/pdf");
            doc1.setCreatedBy("demo");
            doc1.setCreatedDate(LocalDateTime.now().minusDays(5));
            doc1.setModifiedDate(LocalDateTime.now().minusDays(5));
            
            Document doc2 = new Document();
            doc2.setName("Project Proposal");
            doc2.setDescription("Initial project proposal for the new document management system");
            doc2.setFileName("project_proposal.docx");
            doc2.setFilePath("/sample/project_proposal.docx");
            doc2.setFileSize(1024L * 1024 * 2); // 2MB
            doc2.setContentType("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
            doc2.setCreatedBy("demo");
            doc2.setCreatedDate(LocalDateTime.now().minusDays(3));
            doc2.setModifiedDate(LocalDateTime.now().minusDays(1));
            
            Document doc3 = new Document();
            doc3.setName("Meeting Notes");
            doc3.setDescription("Notes from the weekly team meeting");
            doc3.setFileName("meeting_notes.txt");
            doc3.setFilePath("/sample/meeting_notes.txt");
            doc3.setFileSize(1024L * 50); // 50KB
            doc3.setContentType("text/plain");
            doc3.setCreatedBy("admin");
            doc3.setCreatedDate(LocalDateTime.now().minusDays(1));
            doc3.setModifiedDate(LocalDateTime.now().minusDays(1));
            
            documentRepository.save(doc1);
            documentRepository.save(doc2);
            documentRepository.save(doc3);
            
            System.out.println("Sample document data initialized successfully!");
        }
    }
}

