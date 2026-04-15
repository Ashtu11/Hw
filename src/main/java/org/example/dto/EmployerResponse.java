package org.example.dto;

import java.time.LocalDateTime;
import java.util.Set;
import lombok.Data;

@Data
public class EmployerResponse {
    private Long id;
    private String name;
    private String address;
    private LocalDateTime createdDate;
    private LocalDateTime lastModifiedDate;
    private Set<CustomerShortResponse> customers;
}
