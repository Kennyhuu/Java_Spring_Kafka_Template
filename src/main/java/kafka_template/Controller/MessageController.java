package kafka_template.Controller;

import kafka_template.DTO.Order;
import kafka_template.Producer.MessageProducerWithDTO;
import org.springframework.web.bind.annotation.*;

import kafka_template.Producer.MessageProducer;

@RestController
@RequestMapping("/messages")
public class MessageController {

    private final MessageProducer producer;


    public MessageController(MessageProducer producer){
        this.producer = producer;
    }

    @PostMapping
    public String sendMessage(@RequestParam String message){
        producer.send(message);
        return "Message Sent";
    }
}

