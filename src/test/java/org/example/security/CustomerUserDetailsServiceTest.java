package org.example.security;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.util.Optional;
import org.example.dao.jpa.CustomerJpaRepository;
import org.example.model.Customer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

@ExtendWith(MockitoExtension.class)
class CustomerUserDetailsServiceTest {

    @Mock
    private CustomerJpaRepository customerRepository;

    private CustomerUserDetailsService userDetailsService;

    @BeforeEach
    void setUp() {
        userDetailsService = new CustomerUserDetailsService(customerRepository);
    }

    @Test
    void loadUserByUsernameReturnsUserDetailsWhenCustomerExists() {
        Customer customer = new Customer();
        customer.setEmail("user@test.com");
        customer.setPassword("encoded");
        when(customerRepository.findByEmail("user@test.com")).thenReturn(Optional.of(customer));

        UserDetails userDetails = userDetailsService.loadUserByUsername("user@test.com");

        assertEquals("user@test.com", userDetails.getUsername());
        assertEquals("encoded", userDetails.getPassword());
    }

    @Test
    void loadUserByUsernameThrowsWhenCustomerMissing() {
        when(customerRepository.findByEmail("missing@test.com")).thenReturn(Optional.empty());

        assertThrows(
                UsernameNotFoundException.class,
                () -> userDetailsService.loadUserByUsername("missing@test.com")
        );
    }
}
