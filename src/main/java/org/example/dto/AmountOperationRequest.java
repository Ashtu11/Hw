package org.example.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class AmountOperationRequest {
    @NotBlank
    private String number;

    @NotNull
    @Positive
    private Double amount;
}
