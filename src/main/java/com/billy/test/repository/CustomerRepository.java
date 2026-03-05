package com.billy.test.repository;

import com.billy.test.db.Database;
import com.billy.test.model.Customer;
import org.mapdb.DB;
import org.mapdb.HTreeMap;
import org.mapdb.Serializer;

import java.util.List;
import java.util.stream.Collectors;


public class CustomerRepository {

    private final HTreeMap<Long, Customer> customers;

    public CustomerRepository() {

        DB db = Database.getDb();

        customers = db.hashMap("customers", Serializer.LONG, Serializer.JAVA).createOrOpen();
    }

    public Customer save(Customer customer) {

        customers.put(customer.getId(), customer);
        return customer;
    }

    public List<Customer> findAll() {
        return customers.values().stream().collect(Collectors.toList());
    }

    public Customer findById(Long id) {

        return customers.get(id);
    }

    public void delete(Long id) {

        Customer remove = customers.remove(id);
        System.out.println(remove);;
    }
}