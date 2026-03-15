package com.gatherle.ecommerce.com.gatherle.ecommerce.service;

import com.gatherle.ecommerce.com.gatherle.ecommerce.model.Customer;

import java.util.List;
import java.util.Optional;

public interface CustomerService {
    public Customer createCustomer(Customer customer);
    public Optional<Customer> getCustomerById(Long customerId);
    public List<Customer> getAllCustomers();
    public Customer updateCustomer(Customer customer, Long customerId);
    public void deleteCustomerById(Long customerId);
}
