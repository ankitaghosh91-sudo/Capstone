package com.example.customerservice.service;

import java.util.List;
import java.util.Optional;

import com.example.customerservice.entity.Customer;


public interface CustomerService {

    Customer createCustomer(Customer customer);

    List<Customer> getAllCustomers();

    Optional<Customer> getCustomerById(Long id);

}
