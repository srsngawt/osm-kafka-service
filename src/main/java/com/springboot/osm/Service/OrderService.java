package com.springboot.osm.Service;

import com.springboot.osm.Entity.Orders;
import com.springboot.osm.Entity.Product;
import com.springboot.osm.Kafka.Producer.OrderEventProducer;
import com.springboot.osm.Repository.OrderRepo;
import com.springboot.osm.Repository.ProductRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import static com.springboot.osm.Constants.CommonConstants.INSUFFICIENT_STOCK;
import static com.springboot.osm.Constants.CommonConstants.NOT_FOUND;
import static com.springboot.osm.Constants.CommonConstants.ORDER_STATUS_CANCELLED;
import static com.springboot.osm.Constants.CommonConstants.ORDER_STATUS_CREATED;


@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepo orderRepo;
    private final ProductRepo productRepo;
    private final OrderEventProducer orderEventProducer;

    public Orders createOrder(Long uId, Long pId, int qty){
        Product p = productRepo.findById(pId).
                orElseThrow(()-> new RuntimeException(NOT_FOUND));

        if(p.getStock()<qty){
            throw new RuntimeException(INSUFFICIENT_STOCK);
        }

        p.setStock(p.getStock()-qty);
        productRepo.save(p);

        Orders order = new Orders();
        order.setUserId(uId);
        order.setProductId(pId);
        order.setQuantity(qty);
        order.setTotalPrice(p.getPrice()*qty);
        order.setStatus(ORDER_STATUS_CREATED);

        Orders savedOrder = orderRepo.save(order);

        orderEventProducer.produceOrderEvent(savedOrder.getId());

        return savedOrder;

    }
    public Orders cancelOrder(Long oId){
        Orders order = orderRepo.findById(oId).
                orElseThrow(()-> new RuntimeException(NOT_FOUND));

        order.setStatus(ORDER_STATUS_CANCELLED);

        Orders savedOrder = orderRepo.save(order);

        orderEventProducer.cancelUserEvent(savedOrder.getId());

        return savedOrder;
    }
}
