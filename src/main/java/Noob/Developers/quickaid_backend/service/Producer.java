package Noob.Developers.quickaid_backend.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class Producer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public Producer(KafkaTemplate<String,String> kafkaTemplate){
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMassage(String massage){
        kafkaTemplate.send("quick-aid",massage);
//        kafkaTemplate.send("quick-aid",1, null ,massage); for 1st partition
//
        System.out.println("Massage sent" + massage);
    }

}
