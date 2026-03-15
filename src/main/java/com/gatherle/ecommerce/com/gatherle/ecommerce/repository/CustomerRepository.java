package com.gatherle.ecommerce.com.gatherle.ecommerce.repository;

import com.gatherle.ecommerce.com.gatherle.ecommerce.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {}
