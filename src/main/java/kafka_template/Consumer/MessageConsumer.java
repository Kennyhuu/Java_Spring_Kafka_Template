package kafka_template.Consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class MessageConsumer {

    @KafkaListener(
            topics = "messages-topic",
            groupId = "demo-group"
    )
    public void consume(String message) {

        System.out.println(
                "Received: " + message
        );
    }
}