package com.klu.fooddelivery.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klu.fooddelivery.model.Restaurant;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {

    @GetMapping
    public List<Restaurant> getAllRestaurants() {

        return Arrays.asList(
                new Restaurant(1, "Paradise Biryani", "Vijayawada"),
                new Restaurant(2, "Domino's Pizza", "Guntur"),
                new Restaurant(3, "Food Palace", "Amaravati")
        );
    }
}