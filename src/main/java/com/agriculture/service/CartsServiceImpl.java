package com.agriculture.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.agriculture.entity.Carts;
import com.agriculture.repository.CartsRepository;

@Service
public class CartsServiceImpl implements CartsService {

    @Autowired
    private CartsRepository cartRepository;

    public Carts saveCart(Carts cart) {
        return cartRepository.save(cart);
    }

    public List<Carts> getAllCarts() {
        return cartRepository.findAll();
    }

    public Carts getCartById(Integer id) {
        return cartRepository.findById(id).orElse(null);
    }

    public void deleteCart(Integer id) {
        cartRepository.deleteById(id);
    }
}