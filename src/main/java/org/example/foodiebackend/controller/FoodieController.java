package org.example.foodiebackend.controller;

import lombok.RequiredArgsConstructor;
import org.example.foodiebackend.dto.DishDto;
import org.example.foodiebackend.service.FoodieService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class FoodieController {
    private final FoodieService foodieService;
    @QueryMapping
    public List<DishDto> allDishes() {
        return foodieService.getAllDishes();
    }
    @QueryMapping
    public List<DishDto> allDishesByRestaurantId(@Argument int id) {
     return foodieService.getDishesByRestaurantId(id);
    }
}
