package com.example.KERUBO.controller;

import com.example.KERUBO.dto.AddItemRequest;
import com.example.KERUBO.dto.CartResponse;
import com.example.KERUBO.dto.UpdateItemRequest;
import com.example.KERUBO.service.CartService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/carts")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // Create a new cart
    @PostMapping
    public CartResponse createCart(@RequestParam(required = false) String owner) {
        return CartResponse.fromEntity(cartService.createCart(owner));
    }

    // Get cart by ID
    @GetMapping("/{cartId}")
    public CartResponse getCart(@PathVariable Long cartId) {
        return CartResponse.fromEntity(cartService.getCart(cartId));
    }

    // Add item to cart
    @PostMapping("/{cartId}/items")
    public CartResponse addItem(
            @PathVariable Long cartId,
            @RequestBody AddItemRequest request
    ) {
        return CartResponse.fromEntity(
                cartService.addToCart(cartId, request.getProductId(), request.getQty())
        );
    }

    // Update item quantity
    @PutMapping("/{cartId}/items/{itemId}")
    public CartResponse updateItem(
            @PathVariable Long cartId,
            @PathVariable Long itemId,
            @RequestBody UpdateItemRequest request
    ) {
        return CartResponse.fromEntity(
                cartService.updateItemQty(cartId, itemId, request.getQty())
        );
    }

    // Remove specific item
    @DeleteMapping("/{cartId}/items/{itemId}")
    public CartResponse removeItem(@PathVariable Long cartId, @PathVariable Long itemId) {
        return CartResponse.fromEntity(cartService.removeItem(cartId, itemId));
    }

    // Clear the whole cart
    @DeleteMapping("/{cartId}")
    public void clearCart(@PathVariable Long cartId) {
        cartService.clearCart(cartId);
    }


}
