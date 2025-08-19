package org.example.foodiebackend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor

public class Dish extends IdClass{
    private String title;
    @Column(columnDefinition = "text")
    private String slogan;
    private double price;
    private String image;
    @ManyToOne
    private Restaurant restaurant;

    public Dish(String title, String slogan, double price, String image) {
        this.title = title;
        this.slogan = slogan;
        this.price = price;
        this.image = image;
    }
}
