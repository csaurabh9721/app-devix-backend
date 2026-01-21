package com.appdevix.appdevix_backend.controllers;

import com.appdevix.appdevix_backend.dto.ApiResponse;
import com.appdevix.appdevix_backend.dto.ServiceDto;
import com.appdevix.appdevix_backend.dto.CreateServiceRequest;
import com.appdevix.appdevix_backend.dto.UpdateServiceRequest;
import com.appdevix.appdevix_backend.entity.Service;
import com.appdevix.appdevix_backend.service.ServiceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
@RequiredArgsConstructor
@Slf4j
public class ServiceController {
    
    private final ServiceService serviceService;
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<ServiceDto>> createService(@Valid @RequestBody CreateServiceRequest request) {
        log.info("Creating new service: {}", request.getTitle());
        ServiceDto createdService = serviceService.createService(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Service created successfully", createdService));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ServiceDto>> getServiceById(@PathVariable Long id) {
        return serviceService.getServiceById(id)
                .map(service -> ResponseEntity.ok(ApiResponse.success(service)))
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/title/{title}")
    public ResponseEntity<ApiResponse<ServiceDto>> getServiceByTitle(@PathVariable String title) {
        return serviceService.getServiceByTitle(title)
                .map(service -> ResponseEntity.ok(ApiResponse.success(service)))
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<ServiceDto>>> getAllActiveServices() {
        List<ServiceDto> services = serviceService.getAllActiveServices();
        return ResponseEntity.ok(ApiResponse.success(services));
    }
    
    @GetMapping("/active/ordered")
    public ResponseEntity<ApiResponse<List<ServiceDto>>> getActiveServicesOrdered() {
        List<ServiceDto> services = serviceService.getActiveServicesOrdered();
        return ResponseEntity.ok(ApiResponse.success(services));
    }
    
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Page<ServiceDto>>> getAllServices(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "displayOrder") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        Page<ServiceDto> services = serviceService.getAllServices(pageable);
        return ResponseEntity.ok(ApiResponse.success(services));
    }
    
    @GetMapping("/status/{status}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Page<ServiceDto>>> getServicesByStatus(
            @PathVariable Service.ServiceStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<ServiceDto> services = serviceService.getServicesByStatus(status, pageable);
        return ResponseEntity.ok(ApiResponse.success(services));
    }
    
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Page<ServiceDto>>> searchServices(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<ServiceDto> services = serviceService.searchServices(keyword, pageable);
        return ResponseEntity.ok(ApiResponse.success(services));
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<ServiceDto>> updateService(
            @PathVariable Long id,
            @Valid @RequestBody UpdateServiceRequest request) {
        
        ServiceDto updatedService = serviceService.updateService(id, request);
        return ResponseEntity.ok(ApiResponse.success("Service updated successfully", updatedService));
    }
    
    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> changeServiceStatus(
            @PathVariable Long id,
            @RequestParam Service.ServiceStatus status) {
        
        serviceService.changeServiceStatus(id, status);
        return ResponseEntity.ok(ApiResponse.success("Service status changed successfully", null));
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteService(@PathVariable Long id) {
        boolean deleted = serviceService.deleteService(id);
        if (deleted) {
            return ResponseEntity.ok(ApiResponse.success("Service deleted successfully", null));
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/check-title")
    public ResponseEntity<ApiResponse<Boolean>> checkTitleAvailability(@RequestParam String title) {
        boolean exists = serviceService.existsByTitle(title);
        return ResponseEntity.ok(ApiResponse.success(!exists));
    }
    
    @PostMapping("/initialize")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> initializeDefaultServices() {
        serviceService.initializeDefaultServices();
        return ResponseEntity.ok(ApiResponse.success("Default services initialized successfully", null));
    }
}
