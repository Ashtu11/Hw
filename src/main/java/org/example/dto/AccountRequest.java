package org.example.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.example.model.Currency;

@Data
public class AccountRequest {
    @NotNull
    private Currency currency;

    private Double balance;
}
