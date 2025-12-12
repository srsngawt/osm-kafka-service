package com.springboot.osm.Repository;

import com.springboot.osm.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<Product, Long> { }
