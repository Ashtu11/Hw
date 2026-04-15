package org.example.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CustomerRequest {
    @NotBlank
    @Size(min = 2, message = "Name must contain at least 2 characters")
    private String name;

    @NotBlank
    @Pattern(
            regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$",
            message = "Email has invalid format")
    private String email;

    @Min(value = 18, message = "Customer age must be at least 18")
    private Integer age;

    @NotBlank
    @Size(min = 6, message = "Password must contain at least 6 characters")
    private String password;

    @NotBlank
    @Pattern(
            regexp = "^\\+?[0-9\\-() ]{10,20}$",
            message = "Phone number has invalid format")
    private String phoneNumber;
}
