package com.example.KERUBO.dto;

import com.example.KERUBO.model.Cart;

import java.util.List;

public class CartResponse {
    private Long id;
    private String owner;
    private List<CartItemResponse> items;

    public static CartResponse fromEntity(Cart c) {
        CartResponse r = new CartResponse();
        r.id = c.getId();
        r.owner = c.getOwner();
        r.items = c.getItems().stream()
                .map(CartItemResponse::fromEntity)
                .toList();
        return r;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public List<CartItemResponse> getItems() {
        return items;
    }

    public void setItems(List<CartItemResponse> items) {
        this.items = items;
    }
}
