package org.example.foodiebackend.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class DishDto {
    private Integer id;
    private String title;
    private String slogan;
    private double price;
    private String image;
}
