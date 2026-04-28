package com.order.service.order_service.services;


import com.order.service.order_service.OrderDetail;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OrderService {

    public OrderDetail createOrder()
    {
         OrderDetail orderDetail = new OrderDetail();

         orderDetail.setOrderId(UUID.randomUUID().toString());
         orderDetail.setEmail("saikiran@gmail.com");
         orderDetail.setUserPhone("8757297887");
         orderDetail.setUserId("20223018");
         orderDetail.setCourseId(UUID.randomUUID().toString());

         // save to DB

        return orderDetail;
    }
}
