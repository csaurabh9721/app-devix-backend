package com.appdevix.appdevix_backend.dto;

import com.appdevix.appdevix_backend.entity.Service;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateServiceRequest {
    
    @NotBlank(message = "Title is required")
    @Size(max = 100, message = "Title must not exceed 100 characters")
    private String title;
    
    @NotBlank(message = "Description is required")
    @Size(max = 1000, message = "Description must not exceed 1000 characters")
    private String description;
    
    @NotBlank(message = "Icon name is required")
    @Size(max = 50, message = "Icon name must not exceed 50 characters")
    private String iconName;
    
    @NotBlank(message = "Accent color is required")
    @Pattern(regexp = "^#[0-9A-Fa-f]{6}$|^#[0-9A-Fa-f]{8}$|^[a-zA-Z]+$", message = "Invalid color format")
    private String accentColor;
    
    @NotEmpty(message = "Features list cannot be empty")
    @Size(min = 1, max = 10, message = "Must have between 1 and 10 features")
    private List<@NotBlank(message = "Feature cannot be blank") String> features;
    
    private Service.ServiceStatus status = Service.ServiceStatus.ACTIVE;
    
    @Min(value = 0, message = "Display order must be non-negative")
    private Integer displayOrder = 0;
}
