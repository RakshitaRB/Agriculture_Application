package com.agriculture.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.agriculture.entity.CartItems;
import com.agriculture.service.CartItemsService;

@RestController
@RequestMapping("/api/cart-items")
public class CartItemsController {

    @Autowired
    private CartItemsService cartItemService;

    @PostMapping
    public CartItems saveCartItem(@RequestBody CartItems cartItem) {
        return cartItemService.saveCartItem(cartItem);
    }

    @GetMapping
    public List<CartItems> getAllCartItems() {
        return cartItemService.getAllCartItems();
    }

    @GetMapping("/{id}")
    public CartItems getCartItemById(@PathVariable Integer id) {
        return cartItemService.getCartItemById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteCartItem(@PathVariable Integer id) {
        cartItemService.deleteCartItem(id);
        return "Cart item deleted successfully";
    }
}