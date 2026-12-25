package com.example.JavaConnectDB.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDTO {
    private Long id;
    private int price;
    private String image;
    private String title;
    private String description;
}
