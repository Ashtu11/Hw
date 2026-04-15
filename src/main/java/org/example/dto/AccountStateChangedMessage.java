package org.example.dto;

import java.time.LocalDateTime;
import lombok.Builder;
import lombok.Value;
import org.example.model.Currency;

@Value
@Builder
public class AccountStateChangedMessage {
    Long id;
    String number;
    Currency currency;
    Double balance;
    Long customerId;
    String operation;
    LocalDateTime changedAt;
}
