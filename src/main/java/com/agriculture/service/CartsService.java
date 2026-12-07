package com.agriculture.service;

import java.util.List;

import com.agriculture.entity.Carts;

public interface CartsService {
	public Carts saveCart(Carts cart);
	public List<Carts> getAllCarts() ;
	public Carts getCartById(Integer id) ;
	public void deleteCart(Integer id) ;
}
