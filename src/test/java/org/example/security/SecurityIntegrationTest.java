package org.example.security;

import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;
import java.util.Optional;
import org.example.config.SecurityConfig;
import org.example.controller.CustomerController;
import org.example.dao.jpa.CustomerJpaRepository;
import org.example.dto.CustomerResponse;
import org.example.facade.CustomerFacade;
import org.example.model.Customer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.PageImpl;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(controllers = CustomerController.class)
@Import({SecurityConfig.class, CustomerUserDetailsService.class})
class SecurityIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CustomerJpaRepository customerRepository;

    @MockBean
    private CustomerFacade customerFacade;

    @Test
    void shouldRejectUnauthorizedRequest() throws Exception {
        mockMvc.perform(get("/api/customers"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void shouldAllowAuthorizedRequest() throws Exception {
        Customer customer = new Customer();
        customer.setEmail("user@test.com");
        customer.setPassword("$2a$10$R8rqi0/Zm6M7Sa0f2R2t6eb4jY56JfM4QoqU5Q6f0qR44sSrrfQ1i"); // password: secret123
        when(customerRepository.findByEmail("user@test.com")).thenReturn(Optional.of(customer));
        when(customerFacade.getAll(0, 10)).thenReturn(new PageImpl<>(List.of(new CustomerResponse())));

        mockMvc.perform(get("/api/customers").with(httpBasic("user@test.com", "secret123")))
                .andExpect(status().isOk());
    }
}
