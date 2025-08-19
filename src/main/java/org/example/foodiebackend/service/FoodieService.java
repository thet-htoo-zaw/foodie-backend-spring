package org.example.foodiebackend.service;

import lombok.RequiredArgsConstructor;
import org.example.foodiebackend.dao.DishDao;
import org.example.foodiebackend.dto.DishDto;
import org.example.foodiebackend.entity.Dish;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FoodieService {
    /*
    all dishes
    find dishes by restaurant id
     */
    private  final DishDao dishDao;

    public List<DishDto> getAllDishes() {
        return dishDao.findAll()
                .stream()
                .map(this::toDishDto)
                .collect(Collectors.toUnmodifiableList());
    }

    private DishDto toDishDto(Dish dish) {
        DishDto dto = new DishDto();
        dto.setId(dish.getId());
        BeanUtils.copyProperties(dish, dto);
        return dto;
    }
    public List<DishDto> getDishesByRestaurantId(int  restaurantId) {
        return dishDao.findDishByRestaurantId(restaurantId)
                .stream()
                .map(this::toDishDto)
                .collect(Collectors.toUnmodifiableList());
    }

}
