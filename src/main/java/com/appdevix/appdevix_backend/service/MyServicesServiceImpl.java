//package com.appdevix.appdevix_backend.service;
//
//import com.appdevix.appdevix_backend.dto.ServiceDto;
//import com.appdevix.appdevix_backend.dto.CreateServiceRequest;
//import com.appdevix.appdevix_backend.dto.UpdateServiceRequest;
//import com.appdevix.appdevix_backend.entity.MyService;
//import com.appdevix.appdevix_backend.exception.ResourceNotFoundException;
//import com.appdevix.appdevix_backend.exception.ServiceAlreadyExistsException;
//import com.appdevix.appdevix_backend.mapper.ServiceMapper;
//import com.appdevix.appdevix_backend.repository.ServiceRepository;
//import lombok.*;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.Arrays;
//import java.util.List;
//import java.util.Optional;
//
//@Service
//@RequiredArgsConstructor
//@Transactional
//@Slf4j
//public class MyServicesServiceImpl implements MyServicesService {
//
//    private final ServiceRepository serviceRepository;
//    private final ServiceMapper serviceMapper;
//
//    @Override
//    public ServiceDto createService(CreateServiceRequest request) {
//        log.info("Creating new service: {}", request.getTitle());
//
//        if (serviceRepository.existsByTitle(request.getTitle())) {
//            throw new ServiceAlreadyExistsException("Service already exists with title: " + request.getTitle());
//        }
//
//        MyService service = serviceMapper.toEntity(request);
//        MyService savedService = serviceRepository.save(service);
//
//        log.info("Service created successfully with ID: {}", savedService.getId());
//        return serviceMapper.toDto(savedService);
//    }
//
//    @Override
//    @Transactional(readOnly = true)
//    public Optional<ServiceDto> getServiceById(Long id) {
//        return serviceRepository.findById(id)
//                .map(serviceMapper::toDto);
//    }
//
//    @Override
//    @Transactional(readOnly = true)
//    public Optional<ServiceDto> getServiceByTitle(String title) {
//        return serviceRepository.findByTitle(title)
//                .map(serviceMapper::toDto);
//    }
//
//    @Override
//    @Transactional(readOnly = true)
//    public List<ServiceDto> getAllActiveServices() {
//        return serviceRepository.findByStatus(MyService.ServiceStatus.ACTIVE)
//                .stream()
//                .map(serviceMapper::toDto)
//                .toList();
//    }
//
//    @Override
//    @Transactional(readOnly = true)
//    public Page<ServiceDto> getAllServices(Pageable pageable) {
//        return serviceRepository.findAll(pageable)
//                .map(serviceMapper::toDto);
//    }
//
//    @Override
//    @Transactional(readOnly = true)
//    public Page<ServiceDto> getServicesByStatus(MyService.ServiceStatus status, Pageable pageable) {
//        return serviceRepository.findByStatus(status, pageable)
//                .map(serviceMapper::toDto);
//    }
//
//    @Override
//    @Transactional(readOnly = true)
//    public Page<ServiceDto> searchServices(String keyword, Pageable pageable) {
//        return serviceRepository.searchServices(keyword, pageable)
//                .map(serviceMapper::toDto);
//    }
//
//    @Override
//    public ServiceDto updateService(Long id, UpdateServiceRequest request) {
//        log.info("Updating service with ID: {}", id);
//
//        MyService existingService = serviceRepository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Service not found with ID: " + id));
//
//        if (request.getTitle() != null && !request.getTitle().equals(existingService.getTitle())) {
//            if (serviceRepository.existsByTitle(request.getTitle())) {
//                throw new ServiceAlreadyExistsException("Service already exists with title: " + request.getTitle());
//            }
//            existingService.setTitle(request.getTitle());
//        }
//
//        serviceMapper.updateEntityFromDto(request, existingService);
//        MyService updatedService = serviceRepository.save(existingService);
//
//        log.info("Service updated successfully with ID: {}", updatedService.getId());
//        return serviceMapper.toDto(updatedService);
//    }
//
//    @Override
//    public boolean deleteService(Long id) {
//        log.info("Deleting service with ID: {}", id);
//
//        if (!serviceRepository.existsById(id)) {
//            return false;
//        }
//
//        serviceRepository.deleteById(id);
//        log.info("Service deleted successfully with ID: {}", id);
//
//        return true;
//    }
//
//    @Override
//    public boolean changeServiceStatus(Long id, MyService.ServiceStatus status) {
//        log.info("Changing status for service ID: {} to {}", id, status);
//
//        MyService service = serviceRepository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Service not found with ID: " + id));
//
//        service.setStatus(status);
//        serviceRepository.save(service);
//
//        log.info("Service status changed successfully for ID: {}", id);
//        return true;
//    }
//
//    @Override
//    @Transactional(readOnly = true)
//    public boolean existsByTitle(String title) {
//        return serviceRepository.existsByTitle(title);
//    }
//
//    @Override
//    @Transactional(readOnly = true)
//    public List<ServiceDto> getActiveServicesOrdered() {
//        return serviceRepository.findActiveServicesOrdered(MyService.ServiceStatus.ACTIVE)
//                .stream()
//                .map(serviceMapper::toDto)
//                .toList();
//    }
//
//    @Override
//    @Transactional
//    public void initializeDefaultServices() {
//        log.info("Initializing default services");
//
//        if (serviceRepository.count() > 0) {
//            log.info("Services already exist, skipping initialization");
//            return;
//        }
//
//        List<CreateServiceRequest> defaultServices = Arrays.asList(
//            CreateServiceRequest.builder()
//                .title("Mobile App Development")
//                .description("High-quality native and cross-platform mobile applications designed for performance, scalability, and great user experience.")
//                .iconName("phone_iphone")
//                .accentColor("#3949AB")
//                .features(
//                    "iOS & Android Applications,"+
//                    "Flutter & Cross-Platform Development,"+
//                    "App Store & Play Store Deployment"
//                )
//                .displayOrder(0)
//                .build(),
//
//            CreateServiceRequest.builder()
//                .title("Web Application Development")
//                .description("Modern, secure, and scalable web applications built with a strong focus on usability and performance.")
//                .iconName("language")
//                .accentColor("#00897B")
//                .features(
//                    "Responsive Web Applications,"+
//                    "Angular & React Development,"+
//                    "Performance & SEO Optimization"
//                )
//                .displayOrder(1)
//                .build(),
//
//            CreateServiceRequest.builder()
//                .title("Backend & API Development")
//                .description("Robust & Secure backend systems and APIs engineered for scalability, security, and long-term growth.")
//                .iconName("cloud")
//                .accentColor("#6D4C41")
//                .features(
//                    "RESTful API Development,"+
//                    "Spring Boot & .NET Core,"+
//                    "Database Design & Optimization"
//                )
//                .displayOrder(2)
//                .build(),
//
//            CreateServiceRequest.builder()
//                .title("MVP for Startups")
//                .description("End-to-end MVP development to help startups validate ideas, launch faster, and grow confidently.")
//                .iconName("rocket_launch")
//                .accentColor("#D81B60")
//                .features(
//                    "Product Strategy & Planning,"+
//                    "Rapid MVP Development,"+
//                    "Core Feature Implementation"
//                )
//                .displayOrder(3)
//                .build(),
//
//            CreateServiceRequest.builder()
//                .title("App Maintenance & Scaling")
//                .description("Continuous & long term maintenance and scaling support and optimization to keep your product reliable, fast, and scalable.")
//                .iconName("settings")
//                .accentColor("cyan")
//                .features(
//                    "Bug Fixes & Performance Tuning,"+
//                    "Feature Enhancements,"+
//                    "Long-Term Maintenance"
//                )
//                .displayOrder(4)
//                .build(),
//
//            CreateServiceRequest.builder()
//                .title("UI/UX & Product Design")
//                .description("User-centered design that combines aesthetics with usability to deliver engaging digital experiences.")
//                .iconName("design_services")
//                .accentColor("orange")
//                .features(
//                    "UI/UX Design & Prototyping,"+
//                    "Design Systems & Style Guides,"+
//                    "Developer-Ready Design Handoffs"
//                )
//                .displayOrder(5)
//                .build()
//        );
//
//        for (CreateServiceRequest request : defaultServices) {
//            createService(request);
//        }
//
//        log.info("Default services initialized successfully");
//    }
//}
