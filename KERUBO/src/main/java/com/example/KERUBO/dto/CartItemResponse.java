package com.example.KERUBO.dto;

import com.example.KERUBO.model.CartItem;

public class CartItemResponse {
    private Long itemId;
    private Long productId;
    private String productName;
    private Integer quantity;

    public static CartItemResponse fromEntity(CartItem item) {
        CartItemResponse r = new CartItemResponse();
        r.itemId = item.getId();
        r.productId = item.getProduct().getId();
        r.productName = item.getProduct().getName();
        r.quantity = item.getQuantity();
        return r;
    }

    public Long getItemId() {
        return itemId;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
