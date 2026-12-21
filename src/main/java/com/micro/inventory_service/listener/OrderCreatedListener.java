package com.micro.inventory_service.listener;

import com.micro.inventory_service.model.OrderCreatedEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderCreatedListener {


    @RabbitListener(queues = "inventary.queue")
    public void handleOrderCreatedEvent(OrderCreatedEvent event)
    {
     System.out.println("recived ORDER CREATED event"+event);
    }
}
