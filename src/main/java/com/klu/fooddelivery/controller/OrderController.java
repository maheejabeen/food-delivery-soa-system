package com.klu.fooddelivery.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klu.fooddelivery.model.Order;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @PostMapping
    public String placeOrder(@RequestBody Order order) {

        return "Order placed successfully for User ID: "
                + order.getUserId()
                + ", Restaurant ID: "
                + order.getRestaurantId()
                + ", Items: "
                + order.getItems();
    }
}