package com.company.hexagon.config;



import com.company.hexagon.adaptor.in.CreateOrderService;
import ports.OrderRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public CreateOrderService createOrderService(OrderRepository repository) {
        return new CreateOrderService(repository);
    }
}