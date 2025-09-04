package io.agilehandy.embabel.agent;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CustomerRepository {

    private final List<Customer> list;

    public CustomerRepository(List<Customer> list) {
        this.list = new ArrayList<>();
    }

    public Customer add(Customer customer) {
        list.add(customer);
        return customer;
    }

    public boolean delete(Customer customer) {
        if (list.isEmpty()) return false;
        Customer first = list.stream().filter(c -> c.equals(customer)).findFirst()
                .orElseGet(() -> new Customer("__NONE__", "address", "email", "xxx-xxx-xxxx", "issue"));
        if (first.getName().equals("__NONE__"))
            return false;
        else {
            list.remove(first);
            return true;
        }
    }

    public List<Customer> findByName(String name) {
        return list.stream().filter(c -> c.getName().equalsIgnoreCase(name)).toList();
    }

    public List<Customer> findByLikeName(String name) {
        return list.stream().filter(c -> c.getName().contains(name)).toList();
    }

    public void deleteAll() {
        list.clear();
    }

    public List<Customer> findAll() {
        return list;
    }

}
