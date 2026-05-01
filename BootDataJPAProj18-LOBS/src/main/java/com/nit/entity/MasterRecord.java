package com.nit.entity;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name = "JPA_MASTER_RECORD")
@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class MasterRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    // Project Fields
    private String projectName;
    private String clientName;
    private LocalDate startDate;
    private LocalDate endDate;
    private Double budget;
    private Boolean completed;

    // Product Fields
    private String category;
    private Double price;
    private Boolean available;

    // LOB Fields
    @Lob
    private String fileText;

    @Lob
    private byte[] fileImage;

    // Time stamp + Version
    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @Version
    private Integer version;

}