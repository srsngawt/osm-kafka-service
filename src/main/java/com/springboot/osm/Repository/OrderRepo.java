package com.springboot.osm.Repository;

import com.springboot.osm.Entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepo extends JpaRepository<Orders, Long> { }
