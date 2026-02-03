package Noob.Developers.quickaid_backend.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class Consumer {
    @KafkaListener(topics = "learning-kafka", groupId = "quick-aid")
    public void consume(String msg) {
        System.out.println("Received: " + msg);
    }
}
