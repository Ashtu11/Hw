package org.example.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class TransferOperationRequest {
    @NotBlank
    private String fromNumber;

    @NotBlank
    private String toNumber;

    @NotNull
    @Positive
    private Double amount;
}
