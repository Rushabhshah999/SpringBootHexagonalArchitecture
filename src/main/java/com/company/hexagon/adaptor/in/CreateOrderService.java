package com.company.hexagon.adaptor.in;

import ports.CreateOrderUseCase;
import ports.OrderRepository;
import com.company.hexagon.domain.Order;

public class CreateOrderService implements CreateOrderUseCase {

    private final OrderRepository repository;

    public CreateOrderService(OrderRepository repository) {
        this.repository = repository;
    }

    @Override
    public String create(String product, int quantity) {
        Order order = new Order(product, quantity);
        repository.save(order);
        return order.getId();
    }
}