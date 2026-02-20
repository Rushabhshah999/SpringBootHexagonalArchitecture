package com.company.hexagon.domain;

import java.util.UUID;

public class Order {

    private final String id;
    private final String product;
    private final int quantity;

    public Order(String product, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        this.id = UUID.randomUUID().toString();
        this.product = product;
        this.quantity = quantity;
    }

    public String getId() { return id; }
    public String getProduct() { return product; }
    public int getQuantity() { return quantity; }
}