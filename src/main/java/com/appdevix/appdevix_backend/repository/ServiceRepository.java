package com.appdevix.appdevix_backend.repository;

import com.appdevix.appdevix_backend.entity.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ServiceRepository extends JpaRepository<Service, Long> {
    
    Optional<Service> findByTitle(String title);
    
    boolean existsByTitle(String title);
    
    List<Service> findByStatus(Service.ServiceStatus status);
    
    Page<Service> findByStatus(Service.ServiceStatus status, Pageable pageable);
    
    List<Service> findByStatusOrderByDisplayOrderAsc(Service.ServiceStatus status);
    
    @Query("SELECT s FROM Service s WHERE s.title LIKE %:keyword% OR s.description LIKE %:keyword%")
    Page<Service> searchServices(@Param("keyword") String keyword, Pageable pageable);
    
    @Query("SELECT s FROM Service s WHERE s.status = :status ORDER BY s.displayOrder ASC")
    List<Service> findActiveServicesOrdered(@Param("status") Service.ServiceStatus status);
    
    @Query("SELECT COUNT(s) FROM Service s WHERE s.status = :status")
    long countByStatus(@Param("status") Service.ServiceStatus status);
}
