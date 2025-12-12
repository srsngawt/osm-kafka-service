package com.springboot.osm.Controller;

import com.springboot.osm.Dto.OrderRequest;
import com.springboot.osm.Entity.Orders;
import com.springboot.osm.Service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path="/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping(path="/create")
    public Orders create(@RequestBody OrderRequest orderRequest){
        return orderService.createOrder(orderRequest.getUserId(), orderRequest.getProductId(), orderRequest.getQuantity());
    }
}
