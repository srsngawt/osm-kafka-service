package com.springboot.osm.Service;

import com.springboot.osm.Entity.Product;
import com.springboot.osm.Entity.User;
import com.springboot.osm.Repository.ProductRepo;
import com.springboot.osm.Repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepo productRepo;

    public Product createProduct(String name, int price, int stock){
        Product p = new Product();
        p.setName(name);
        p.setPrice(price);
        p.setStock(stock);
        return productRepo.save(p);
    }
}
