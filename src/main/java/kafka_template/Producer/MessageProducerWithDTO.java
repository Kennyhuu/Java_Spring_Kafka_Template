package kafka_template.Producer;

import kafka_template.DTO.Order;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class MessageProducerWithDTO {

    private final KafkaTemplate<String, Order> kafkaTemplateOrder;

    public MessageProducerWithDTO(KafkaTemplate<String, Order> kafkaTemplateOrder) {
        this.kafkaTemplateOrder = kafkaTemplateOrder;
    }
    public void sendOrder(Order message){
        kafkaTemplateOrder.send(
                "orders-topic", message
        );
    }
}
