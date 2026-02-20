package com.company.hexagon.adaptor.in;


import org.springframework.web.bind.annotation.*;
import ports.CreateOrderUseCase;
import ports.OrderRequest;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final CreateOrderUseCase useCase;

    public OrderController(CreateOrderUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping
    public String create(@RequestBody OrderRequest request) {
        return useCase.create(request.product(), request.quantity());
    }

    @GetMapping("/ping")
    public String home() {
        return "Welcome to Hexagonal Orders API!";
    }
}