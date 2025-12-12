package com.springboot.osm.Dto;

import lombok.Data;

@Data
public class ProductRequest {
    private String name;
    private int price;
    private int stock;
}
