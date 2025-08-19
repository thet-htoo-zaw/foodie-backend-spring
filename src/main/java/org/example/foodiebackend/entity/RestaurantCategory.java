package org.example.foodiebackend.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class RestaurantCategory extends IdClass{
    private String categoryName;

    @OneToMany(cascade = CascadeType.ALL,orphanRemoval = true, mappedBy = "restaurantCategory")
    private List<Restaurant> restaurants = new ArrayList<>();

    public void addRestaurant(Restaurant restaurant) {
        restaurant.setRestaurantCategory(this);
        restaurants.add(restaurant);
    }
}
