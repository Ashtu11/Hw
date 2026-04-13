package org.example.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "accounts")
public class Account extends AbstractEntity {
    private String number;
    @Enumerated(EnumType.STRING)
    private Currency currency;
    private Double balance;
    @ManyToOne
    @JoinColumn(name = "customer_id")
    @JsonIgnoreProperties("accounts")
    private Customer customer;

    public Account() {
    }

    public Account(Currency currency, Customer customer) {
        this.currency = currency;
        this.customer = customer;
        this.balance = 0.0;
        this.number = UUID.randomUUID().toString();
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public Currency getCurrency() {
        return currency;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    @PrePersist
    public void beforeSave() {
        if (number == null || number.isBlank()) {
            number = UUID.randomUUID().toString();
        }
        if (balance == null) {
            balance = 0.0;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Account account)) {
            return false;
        }
        return Objects.equals(getId(), account.getId())
                && Objects.equals(number, account.number)
                && currency == account.currency
                && Objects.equals(balance, account.balance);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), number, currency, balance);
    }

    @Override
    public String toString() {
        return "Account{"
                + "id=" + getId()
                + ", number='" + number + '\''
                + ", currency=" + currency
                + ", balance=" + balance
                + ", customerId=" + (customer == null ? null : customer.getId())
                + '}';
    }
}
