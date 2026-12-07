package com.agriculture.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.agriculture.entity.Carts;
import com.agriculture.service.CartsService;

@RestController
@RequestMapping("/api/carts")
public class CartsController {

    @Autowired
    private CartsService cartService;

    @PostMapping
    public Carts saveCart(@RequestBody Carts cart) {
        return cartService.saveCart(cart);
    }

    @GetMapping
    public List<Carts> getAllCarts() {
        return cartService.getAllCarts();
    }

    @GetMapping("/{id}")
    public Carts getCartById(@PathVariable Integer id) {
        return cartService.getCartById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteCart(@PathVariable Integer id) {
        cartService.deleteCart(id);
        return "Cart deleted successfully";
    }
}