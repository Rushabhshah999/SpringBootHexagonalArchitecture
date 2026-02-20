package com.company.hexagon.adaptor.out;

import com.company.hexagon.domain.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataOrderRepository
        extends JpaRepository<OrderEntity, String> {
}