package com.billy.test.service;

import com.billy.test.model.Customer;
import com.billy.test.repository.CustomerRepository;

import java.util.List;
import java.util.Map;

public class CustomerService {

    private final CustomerRepository repository = new CustomerRepository();

    public Customer create(Customer customer) {

        if (repository.findById(customer.getId()) != null) {
            throw new RuntimeException("Customer with id " + customer.getId() + " already exists");
        }

        repository.save(customer);
        return customer;
    }

    public Customer find(Long id) {

        return repository.findById(id);
    }

    public List<Customer> findAll() {

        return repository.findAll();
    }

    public Customer update(Long id, Customer customer) {

        Customer byId = repository.findById(id);
        if (byId == null) {
            new RuntimeException("no existe en BD");
        }
        repository.save(customer);
        return customer;
    }

    public void delete(Long id) {
        Customer byId = repository.findById(id);
        if (byId == null) {
            new RuntimeException("no existe en BD");
        }
        repository.delete(id);
    }
}
