package org.example.dto;

import org.example.model.Currency;

public class CreateAccountRequest {
    private Currency currency;

    public Currency getCurrency() {
        return currency;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }
}
