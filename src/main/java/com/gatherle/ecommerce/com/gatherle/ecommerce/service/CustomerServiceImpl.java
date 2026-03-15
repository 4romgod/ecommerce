package com.gatherle.ecommerce.com.gatherle.ecommerce.service;

import com.gatherle.ecommerce.com.gatherle.ecommerce.model.Customer;
import com.gatherle.ecommerce.com.gatherle.ecommerce.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public Optional<Customer> getCustomerById(Long customerId) {
        return customerRepository.findById(customerId);
    }

    @Override
    public Customer updateCustomer(Customer customer, Long customerId) {
        return customerRepository.findById(customerId)
                .map((existingCustomer) -> {
                    existingCustomer.setEmail(existingCustomer.getEmail());
                    existingCustomer.setFirstName(existingCustomer.getFirstName());
                    existingCustomer.setLastName(existingCustomer.getLastName());
                    existingCustomer.setPhoneNumber(existingCustomer.getPhoneNumber());
                    return customerRepository.save(existingCustomer);
                }).orElseThrow(() -> new RuntimeException("Customer Not Found with ID: " + customerId));
    }

    @Override
    public void deleteCustomerById(Long customerId) {
        if (!customerRepository.existsById(customerId)) {
            throw new RuntimeException("Customer Not Found with ID: " + customerId);
        }
        customerRepository.deleteById(customerId);
    }
}
