package org.example.facade;

import java.util.Set;
import java.util.stream.Collectors;
import org.example.dto.CustomerShortResponse;
import org.example.dto.EmployerRequest;
import org.example.dto.EmployerResponse;
import org.example.model.Employer;
import org.example.service.EmployerService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class EmployerFacade {
    private final EmployerService employerService;
    private final ModelMapper modelMapper;

    public EmployerFacade(EmployerService employerService, ModelMapper modelMapper) {
        this.employerService = employerService;
        this.modelMapper = modelMapper;
    }

    public java.util.List<EmployerResponse> getAll() {
        return employerService.getAll().stream().map(this::toResponse).toList();
    }

    public EmployerResponse getById(long id) {
        Employer employer = employerService.getById(id);
        return employer == null ? null : toResponse(employer);
    }

    public EmployerResponse create(EmployerRequest request) {
        Employer employer = modelMapper.map(request, Employer.class);
        return toResponse(employerService.create(employer));
    }

    public EmployerResponse update(long id, EmployerRequest request) {
        Employer updated = employerService.update(id, modelMapper.map(request, Employer.class));
        return updated == null ? null : toResponse(updated);
    }

    public boolean delete(long id) {
        return employerService.delete(id);
    }

    public boolean addCustomer(long employerId, long customerId) {
        return employerService.addCustomer(employerId, customerId);
    }

    public boolean removeCustomer(long employerId, long customerId) {
        return employerService.removeCustomer(employerId, customerId);
    }

    private EmployerResponse toResponse(Employer employer) {
        EmployerResponse response = modelMapper.map(employer, EmployerResponse.class);
        Set<CustomerShortResponse> customers = employer.getCustomers().stream()
                .map(customer -> modelMapper.map(customer, CustomerShortResponse.class))
                .collect(Collectors.toSet());
        response.setCustomers(customers);
        return response;
    }
}
