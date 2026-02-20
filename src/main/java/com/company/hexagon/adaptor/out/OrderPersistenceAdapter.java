package com.company.hexagon.adaptor.out;


import com.company.hexagon.domain.OrderEntity;
import com.company.hexagon.domain.Order;
import ports.OrderRepository;
import org.springframework.stereotype.Component;

@Component
public class OrderPersistenceAdapter implements OrderRepository {

    private final SpringDataOrderRepository repository;

    public OrderPersistenceAdapter(SpringDataOrderRepository repository) {
        this.repository = repository;
    }

    @Override
    public void save(Order order) {
        OrderEntity entity =
                new OrderEntity(order.getId(), order.getProduct(), order.getQuantity());
        repository.save(entity);
    }
}
