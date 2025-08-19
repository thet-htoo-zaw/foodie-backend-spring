package org.example.foodiebackend.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Restaurant extends IdClass {
    private String title;
    private String email;
    private String phoneNumber;
    private LocalTime openingHour;
    private LocalTime closingHour;
    private String address;

    public Restaurant(String title, String email, String phoneNumber, LocalTime openingHour, LocalTime closingHour, String address) {
        this.title = title;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.openingHour = openingHour;
        this.closingHour = closingHour;
        this.address = address;
    }

    @ManyToOne
    private  RestaurantCategory restaurantCategory;
    @OneToMany(mappedBy = "restaurant",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Dish> dishes = new ArrayList<>();

    public  void addDish(Dish dish){
        dish.setRestaurant(this);
        this.dishes.add(dish);
    }
}
