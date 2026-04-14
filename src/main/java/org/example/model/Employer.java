package org.example.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import java.util.HashSet;
import java.util.Set;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "employers")
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true, of = {"name", "address"})
@ToString(callSuper = true, exclude = {"customers"})
public class Employer extends AbstractEntity {
    private String name;
    private String address;

    @ManyToMany(mappedBy = "employers", fetch = FetchType.LAZY)
    @JsonIgnoreProperties("employers")
    private Set<Customer> customers = new HashSet<>();

    public Employer(String name, String address) {
        this.name = name;
        this.address = address;
        this.customers = new HashSet<>();
    }
}
