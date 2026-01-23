//package com.appdevix.appdevix_backend.entity;
//
//import jakarta.persistence.*;
//import lombok.*;
//
//import java.time.LocalDateTime;
//
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//@Entity
//@Table(name = "services")
//public class MyService {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @NonNull
//    @Column(nullable = false)
//    private String title;
//
//    @NonNull
//    @Column(nullable = false, columnDefinition = "TEXT")
//    private String description;
//
//    @NonNull
//    @Column(name = "icon_name", nullable = false)
//    private String iconName;
//
//    @NonNull
//    @Column(name = "accent_color", nullable = false)
//    private String accentColor;
//
//
//    private String features;
//
//    @Enumerated(EnumType.STRING)
//    @Column(nullable = false)
//    private ServiceStatus status = ServiceStatus.ACTIVE;
//
//    @Column(name = "display_order")
//    private Integer displayOrder = 0;
//
//    @Column(name = "created_at")
//    private LocalDateTime createdAt = LocalDateTime.now();
//
//    @Column(name = "updated_at")
//    private LocalDateTime updatedAt = LocalDateTime.now();
//
//    @PreUpdate
//    public void preUpdate() {
//        updatedAt = LocalDateTime.now();
//    }
//
//    public enum ServiceStatus {
//        ACTIVE, INACTIVE, DRAFT
//    }
//}
