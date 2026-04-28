package com.notification.service.notification_service.functions;

import com.notification.service.notification_service.dto.OrderDetail;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Function;

@Configuration
public class OrderNotificationFunction {

    @Bean
    public Function<OrderDetail , String>  orderEventReceiver()
    {
        return ( orderDetail -> {
//            process
            System.out.println("Sending notification to user");
            logicToSendEmailAndMessageToUser(orderDetail.getEmail() , orderDetail.getUserPhone());

            return "Order Notification is sent to user";
        });
    }

    private void logicToSendEmailAndMessageToUser(String email, String userPhone) {

        System.out.println("Sending email to : "+ email);
        System.out.println("Sending message to : "+ userPhone);
        System.out.println("Notification sent to user");
        System.out.println("-------------------------");
    }
}
