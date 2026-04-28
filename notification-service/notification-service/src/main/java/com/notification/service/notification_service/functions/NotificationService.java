package com.notification.service.notification_service.functions;

import com.notification.service.notification_service.dto.OrderInformation;
import org.apache.tomcat.util.http.fileupload.FileUploadBase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Function;
import java.util.function.Supplier;

@Configuration
public class NotificationService {

    @Bean
    public Supplier<String> testing()
    {
        return  ()-> "This is testing";
    }

    @Bean
    public Function<String,String> sayHello()
    {
        return (message)->"Hi how are you "+message;
    }

    @Bean
    public Function<OrderInformation,String> orderNotification()
    {
        return orderInformation -> {
            
            sendNotification(orderInformation);
            System.out.println(orderInformation.getEmailId());
            System.out.println(orderInformation.getPrice());
            System.out.println(orderInformation.getUserPhone());
            System.out.println(orderInformation.getCreatedDate());
            
            return orderInformation.getOrderId();
        };
    }

    private void sendNotification(OrderInformation orderInformation) {
    }
}
