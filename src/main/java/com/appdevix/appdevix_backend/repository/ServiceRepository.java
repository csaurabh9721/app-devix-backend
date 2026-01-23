//package com.appdevix.appdevix_backend.repository;
//
//import com.appdevix.appdevix_backend.entity.MyService;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//import java.util.Optional;
//
//@Repository
//public interface ServiceRepository extends JpaRepository<MyService, Long> {
//
//    Optional<MyService> findByTitle(String title);
//
//    boolean existsByTitle(String title);
//
//    List<MyService> findByStatus(MyService.ServiceStatus status);
//
//    Page<MyService> findByStatus(MyService.ServiceStatus status, Pageable pageable);
//
//    List<MyService> findByStatusOrderByDisplayOrderAsc(MyService.ServiceStatus status);
//
//    @Query("SELECT s FROM MyService s WHERE s.title LIKE %:keyword% OR s.description LIKE %:keyword%")
//    Page<MyService> searchServices(@Param("keyword") String keyword, Pageable pageable);
//
//    @Query("SELECT s FROM MyService s WHERE s.status = :status ORDER BY s.displayOrder ASC")
//    List<MyService> findActiveServicesOrdered(@Param("status") MyService.ServiceStatus status);
//
//    @Query("SELECT COUNT(s) FROM MyService s WHERE s.status = :status")
//    long countByStatus(@Param("status") MyService.ServiceStatus status);
//}
