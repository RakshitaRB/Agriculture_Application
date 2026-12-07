package com.agriculture.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.agriculture.entity.OrderItems;
import com.agriculture.service.OrderItemsService;

@RestController
@RequestMapping("/api/order-items")
public class OrderItemsController {

    @Autowired
    private OrderItemsService orderItemService;

    @PostMapping
    public OrderItems saveOrderItem(@RequestBody OrderItems orderItem) {
        return orderItemService.saveOrderItem(orderItem);
    }

    @GetMapping
    public List<OrderItems> getAllOrderItems() {
        return orderItemService.getAllOrderItems();
    }

    @GetMapping("/{id}")
    public OrderItems getOrderItemById(@PathVariable Integer id) {
        return orderItemService.getOrderItemById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteOrderItem(@PathVariable Integer id) {
        orderItemService.deleteOrderItem(id);
        return "Order item deleted successfully";
    }
}