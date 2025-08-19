package org.example.foodiebackend.entity;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter

public class Remark extends IdClass{
    private String remark;
    private String status;
    private LocalDate remarkDate;
}
