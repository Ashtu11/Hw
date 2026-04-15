package org.example.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import lombok.Data;

@Data
public class CustomerResponse {
    private Long id;
    private String name;
    private String email;
    private Integer age;
    private String phoneNumber;
    private LocalDateTime createdDate;
    private LocalDateTime lastModifiedDate;
    private List<AccountResponse> accounts;
    private Set<EmployerShortResponse> employers;
}
