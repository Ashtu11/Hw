package org.example.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "employers")
public class Employer extends AbstractEntity {
    private String name;
    private String address;

    @ManyToMany(mappedBy = "employers", fetch = FetchType.LAZY)
    @JsonIgnoreProperties("employers")
    private Set<Customer> customers;

    public Employer() {
        this.customers = new HashSet<>();
    }

    public Employer(String name, String address) {
        this.name = name;
        this.address = address;
        this.customers = new HashSet<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Set<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(Set<Customer> customers) {
        this.customers = customers;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Employer employer)) {
            return false;
        }
        return Objects.equals(getId(), employer.getId())
                && Objects.equals(name, employer.name)
                && Objects.equals(address, employer.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), name, address);
    }

    @Override
    public String toString() {
        return "Employer{"
                + "id=" + getId()
                + ", name='" + name + '\''
                + ", address='" + address + '\''
                + ", customersCount=" + (customers == null ? 0 : customers.size())
                + '}';
    }
}
