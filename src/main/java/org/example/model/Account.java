package org.example.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.util.UUID;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "accounts")
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true, of = {"number", "currency", "balance"})
@ToString(callSuper = true, exclude = {"customer"})
public class Account extends AbstractEntity {
    private String number;
    @Enumerated(EnumType.STRING)
    private Currency currency;
    private Double balance;
    @ManyToOne
    @JoinColumn(name = "customer_id")
    @JsonIgnoreProperties("accounts")
    private Customer customer;

    public Account(Currency currency, Customer customer) {
        this.currency = currency;
        this.customer = customer;
        this.balance = 0.0;
        this.number = UUID.randomUUID().toString();
    }

    @PrePersist
    @PreUpdate
    public void beforeSaveOrUpdate() {
        if (number == null || number.isBlank()) {
            number = UUID.randomUUID().toString();
        }
        if (balance == null) {
            balance = 0.0;
        }
    }
}
