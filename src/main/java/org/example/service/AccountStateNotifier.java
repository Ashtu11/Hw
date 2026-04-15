package org.example.service;

import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.example.dto.AccountStateChangedMessage;
import org.example.model.Account;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AccountStateNotifier {

    private final SimpMessagingTemplate messagingTemplate;

    public void notifyStateChanged(Account account, String operation) {
        AccountStateChangedMessage message = AccountStateChangedMessage.builder()
                .id(account.getId())
                .number(account.getNumber())
                .currency(account.getCurrency())
                .balance(account.getBalance())
                .customerId(account.getCustomer() == null ? null : account.getCustomer().getId())
                .operation(operation)
                .changedAt(LocalDateTime.now())
                .build();

        messagingTemplate.convertAndSend("/topic/accounts/state-changes", message);
    }
}
