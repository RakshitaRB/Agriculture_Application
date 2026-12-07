package com.agriculture.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.agriculture.entity.OrderItems;
import com.agriculture.repository.OrderItemsRepository;

@Service
public class OrderItemsService {

    @Autowired
    private OrderItemsRepository orderItemRepository;

    public OrderItems saveOrderItem(OrderItems item) {
        return orderItemRepository.save(item);
    }

    public List<OrderItems> getAllOrderItems() {
        return orderItemRepository.findAll();
    }

    public OrderItems getOrderItemById(Integer id) {
        return orderItemRepository.findById(id).orElse(null);
    }

    public void deleteOrderItem(Integer id) {
        orderItemRepository.deleteById(id);
    }
}