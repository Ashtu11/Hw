package org.example.dto;

import java.time.LocalDateTime;
import lombok.Data;
import org.example.model.Currency;

@Data
public class AccountResponse {
    private Long id;
    private String number;
    private Currency currency;
    private Double balance;
    private Long customerId;
    private LocalDateTime createdDate;
    private LocalDateTime lastModifiedDate;
}
