package com.example.KERUBO.service;

import com.example.KERUBO.model.Cart;
import com.example.KERUBO.model.CartItem;
import com.example.KERUBO.model.Product;
import com.example.KERUBO.repository.CartItemRepository;
import com.example.KERUBO.repository.CartRepository;
import com.example.KERUBO.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class CartService {
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final CartItemRepository cartItemRepository;

    public CartService(CartRepository cartRepository, ProductRepository productRepository, CartItemRepository cartItemRepository) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
        this.cartItemRepository = cartItemRepository;
    }
    public Cart createCart(String owner) {
        Cart cart = new Cart();
        cart.setOwner(owner);
        return cartRepository.save(cart);
    }
    @Transactional
    public Cart addToCart(Long cartId, Long productId, int qty) {
        Cart cart = cartRepository.findById(cartId).orElseThrow();
        Product p = productRepository.findById(productId).orElseThrow();
// check stock (simple)
        if (p.getStock() < qty) throw new IllegalArgumentException("Not enough stock");


// find existing item
        CartItem existing = cart.getItems().stream()
                .filter(i -> i.getProduct().getId().equals(productId))
                .findFirst().orElse(null);
        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + qty);
        } else {
            CartItem item = new CartItem(p, qty);
            cart.addItem(item);
        }
        return cartRepository.save(cart);
    }

    @Transactional
    public Cart removeItem(Long cartId, Long itemId) {
        Cart cart = cartRepository.findById(cartId).orElseThrow();
        CartItem item = cartItemRepository.findById(itemId).orElseThrow();
        cart.removeItem(item);
        cartItemRepository.delete(item);
        return cart;
    }


    public Cart getCart(Long cartId) { return cartRepository.findById(cartId).orElseThrow(); }


    @Transactional
    public void clearCart(Long cartId) {
        Cart cart = cartRepository.findById(cartId).orElseThrow();
        cart.getItems().clear();
        cartRepository.save(cart);
    }

    @Transactional
    public Cart updateItemQty(Long cartId, Long itemId, int qty) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));
        CartItem item = cartItemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        // Optional: check if item belongs to this cart
        if (!item.getCart().getId().equals(cartId)) {
            throw new RuntimeException("Item does not belong to this cart");
        }

        // Update quantity
        item.setQuantity(qty);
        cartItemRepository.save(item);

        // Return updated cart
        return cartRepository.findById(cartId).orElseThrow();
    }
}
