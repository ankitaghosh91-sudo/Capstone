package com.example.customerservice.service_impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.customerservice.entity.Customer;
import com.example.customerservice.repository.CustomerRepository;
import com.example.customerservice.service.CustomerService;

import lombok.AllArgsConstructor;


@Service
@AllArgsConstructor
public class CustomerServiceImpl implements CustomerService{

    private final CustomerRepository customerRepository ;

    @Override
    public Customer createCustomer(Customer customer){
        if ("500-test".equals(customer.getName())) {
        throw new RuntimeException("Testing internal server error");
        }
        return customerRepository.save(customer);
    }

    @Override
    public List<Customer> getAllCustomers(){
        return customerRepository.findAll();
    }

    @Override
    public Optional<Customer> getCustomerById(Long id){
        return customerRepository.findById(id);
    }

}
