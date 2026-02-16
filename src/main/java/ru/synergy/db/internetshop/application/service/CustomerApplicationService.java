package ru.synergy.db.internetshop.application.service;

import ru.synergy.db.internetshop.domain.customer.Customer;
import ru.synergy.db.internetshop.infrastructure.repository.InMemoryCustomerRepository;

public class CustomerApplicationService {
    private final InMemoryCustomerRepository customerRepository;

    public CustomerApplicationService(InMemoryCustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public void assignCart(String customerId, String cartId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new IllegalStateException("Customer not found: " + customerId));
        customer.assignCart(cartId);
        customerRepository.save(customer);
    }

    public void registerOrder(String customerId, String orderId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new IllegalStateException("Customer not found: " + customerId));
        customer.registerOrder(orderId);
        customerRepository.save(customer);
    }
}
