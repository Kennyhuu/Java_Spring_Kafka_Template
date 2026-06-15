package kafka_template.Consumer;

import kafka_template.DTO.Order;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class MessageConsumerDTO {
    @KafkaListener(
            topics = "orders-topic",
            groupId = "order-group"
    )

    public void consumer(Order order){
        System.out.println("Received Order:");
        System.out.println("ID: " + order.id());
        System.out.println("Product: " + order.product());
        System.out.println("Price: " + order.price());
    }
}
