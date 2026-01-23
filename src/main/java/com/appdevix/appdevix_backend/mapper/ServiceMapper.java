//package com.appdevix.appdevix_backend.mapper;
//
//import com.appdevix.appdevix_backend.dto.ServiceDto;
//import com.appdevix.appdevix_backend.dto.CreateServiceRequest;
//import com.appdevix.appdevix_backend.dto.UpdateServiceRequest;
//import com.appdevix.appdevix_backend.entity.MyService;
//import org.springframework.stereotype.Component;
//
//@Component
//public class ServiceMapper {
//
//    public ServiceDto toDto(MyService service) {
//        if (service == null) {
//            return null;
//        }
//
//        return ServiceDto.builder()
//                .id(service.getId())
//                .title(service.getTitle())
//                .description(service.getDescription())
//                .iconName(service.getIconName())
//                .accentColor(service.getAccentColor())
//                .features(service.getFeatures())
//                .status(service.getStatus())
//                .displayOrder(service.getDisplayOrder())
//                .build();
//    }
//
//    public MyService toEntity(CreateServiceRequest request) {
//        if (request == null) {
//            return null;
//        }
//
//        return MyService.builder()
//                .title(request.getTitle())
//                .description(request.getDescription())
//                .iconName(request.getIconName())
//                .accentColor(request.getAccentColor())
//                .features(request.getFeatures())
//                .status(request.getStatus())
//                .displayOrder(request.getDisplayOrder())
//                .build();
//    }
//
//    public void updateEntityFromDto(UpdateServiceRequest request, MyService service) {
//        if (request == null || service == null) {
//            return;
//        }
//
//        if (request.getTitle() != null) {
//            service.setTitle(request.getTitle());
//        }
//        if (request.getDescription() != null) {
//            service.setDescription(request.getDescription());
//        }
//        if (request.getIconName() != null) {
//            service.setIconName(request.getIconName());
//        }
//        if (request.getAccentColor() != null) {
//            service.setAccentColor(request.getAccentColor());
//        }
//        if (request.getFeatures() != null) {
//            service.setFeatures(request.getFeatures());
//        }
//        if (request.getStatus() != null) {
//            service.setStatus(request.getStatus());
//        }
//        if (request.getDisplayOrder() != null) {
//            service.setDisplayOrder(request.getDisplayOrder());
//        }
//    }
//}
