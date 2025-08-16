package com.example.documentmanager.repository;

import com.example.documentmanager.model.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DocumentRepository extends JpaRepository<Document, Long> {
    
    List<Document> findByCreatedByOrderByCreatedDateDesc(String createdBy);
    
    List<Document> findByNameContainingIgnoreCaseOrderByCreatedDateDesc(String name);
    
    @Query("SELECT d FROM Document d WHERE d.createdBy = :createdBy AND " +
           "(LOWER(d.name) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(d.description) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(d.fileName) LIKE LOWER(CONCAT('%', :searchTerm, '%')))")
    List<Document> searchDocuments(@Param("createdBy") String createdBy, @Param("searchTerm") String searchTerm);
    
    @Query("SELECT COUNT(d) FROM Document d WHERE d.createdBy = :createdBy")
    long countByCreatedBy(@Param("createdBy") String createdBy);
    
    @Query("SELECT COALESCE(SUM(d.fileSize), 0) FROM Document d WHERE d.createdBy = :createdBy")
    long getTotalFileSizeByCreatedBy(@Param("createdBy") String createdBy);
}
