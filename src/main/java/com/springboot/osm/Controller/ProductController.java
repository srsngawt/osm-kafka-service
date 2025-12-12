package com.springboot.osm.Controller;


import com.springboot.osm.Dto.ProductRequest;
import com.springboot.osm.Entity.Product;
import com.springboot.osm.Service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path="/product/")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping(path="create")
    public Product create(@RequestBody ProductRequest req){
        return productService.createProduct(req.getName(), req.getPrice(), req.getStock());
    }

}
