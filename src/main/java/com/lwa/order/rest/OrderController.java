package com.lwa.order.rest;

import com.lwa.order.dao.OrderDao;
import com.lwa.order.entity.Orders;
import com.lwa.order.service.KafkaService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;


@RestController
@RequestMapping("/api/v1/order")
@RequiredArgsConstructor
public class OrderController {


    private final KafkaService kafkaService;

    @Autowired
    private OrderDao orderDao;


    @GetMapping
    public String getOrder()
    {
        return "Hello, Welcome to order service";
    }

    @PostMapping("/update")
    public  String updateOrder(@RequestBody String item)
    {
        kafkaService.updateOrder(item);
        return item;
    }

    @PostMapping("/create")
    public Orders createOrder(@RequestBody Orders orders)
    {
        orders.setOrderId(UUID.randomUUID().toString());

        orderDao.save(orders);
        return orders;
    }

    @GetMapping("/getOrder")
    public Orders getOrder(@RequestParam String orderId)
    {
        return orderDao.get(orderId);
    }
}
