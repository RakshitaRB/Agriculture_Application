package com.agriculture.service;

import java.util.List;

import com.agriculture.entity.CartItems;

public interface CartItemsService {
	
	public CartItems saveCartItem(CartItems item);
	public List<CartItems> getAllCartItems();
	public CartItems getCartItemById(Integer id);
	public void deleteCartItem(Integer id);

}
