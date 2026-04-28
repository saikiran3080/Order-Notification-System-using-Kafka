package com.order.service.order_service.controllers;


import com.order.service.order_service.OrderDetail;
import com.order.service.order_service.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
    private OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<?> createOrder()
    {
//        Order Create Logic
        OrderDetail order = this.orderService.createOrder();
//        send notification to notification service
        OrderCreatedNotification(order);
        return  ResponseEntity.ok("Created Order");
    }

    @Autowired
    private StreamBridge streamBridge;
    private void OrderCreatedNotification(OrderDetail orderDetail) {
//        logic to send notification to notification service
        boolean send=streamBridge.send("orderCreatedEvent-out-0",orderDetail);
        if(send)
        {
            System.out.println("Event is successfully sent to notification service");
        }else
        {
            System.out.println("Event Fail");
        }

    }
}
