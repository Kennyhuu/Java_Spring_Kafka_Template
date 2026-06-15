package kafka_template.Controller;

import kafka_template.DTO.Order;
import kafka_template.Producer.MessageProducerWithDTO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class MessageControllerDTO {

    private final MessageProducerWithDTO producer;

    public MessageControllerDTO(MessageProducerWithDTO producer) {
        this.producer = producer;
    }

    @PostMapping
    public String sendOrder(@RequestBody Order order) {

        producer.sendOrder(order);

        return "Order sent to Kafka";
    }
}
