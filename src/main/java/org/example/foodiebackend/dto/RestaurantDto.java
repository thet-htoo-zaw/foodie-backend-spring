package org.example.foodiebackend.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalTime;

@Getter
@Setter
@ToString
public class RestaurantDto {
    private Integer id;
    private String title;
    private String email;
    private String phoneNumber;
    private LocalTime openingHour;
    private LocalTime closingHour;
    private String address;
}
