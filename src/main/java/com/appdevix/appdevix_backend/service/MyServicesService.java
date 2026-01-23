//package com.appdevix.appdevix_backend.service;
//
//import com.appdevix.appdevix_backend.dto.ServiceDto;
//import com.appdevix.appdevix_backend.dto.CreateServiceRequest;
//import com.appdevix.appdevix_backend.dto.UpdateServiceRequest;
//import com.appdevix.appdevix_backend.entity.MyService;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
//
//import java.util.List;
//import java.util.Optional;
//
//public interface MyServicesService {
//
//    ServiceDto createService(CreateServiceRequest request);
//
//    Optional<ServiceDto> getServiceById(Long id);
//
//    Optional<ServiceDto> getServiceByTitle(String title);
//
//    List<ServiceDto> getAllActiveServices();
//
//    Page<ServiceDto> getAllServices(Pageable pageable);
//
//    Page<ServiceDto> getServicesByStatus(MyService.ServiceStatus status, Pageable pageable);
//
//    Page<ServiceDto> searchServices(String keyword, Pageable pageable);
//
//    ServiceDto updateService(Long id, UpdateServiceRequest request);
//
//    boolean deleteService(Long id);
//
//    boolean changeServiceStatus(Long id, MyService.ServiceStatus status);
//
//    boolean existsByTitle(String title);
//
//    List<ServiceDto> getActiveServicesOrdered();
//
//    void initializeDefaultServices();
//}
