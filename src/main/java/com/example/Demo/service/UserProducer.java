package com.example.Demo.service;


import com.example.Demo.model.UserModel;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class UserProducer {

    private final KafkaTemplate<String, UserModel> kafkaTemplate;

    public UserProducer(KafkaTemplate<String, UserModel> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void   send(UserModel userModel) {
        kafkaTemplate.send("test-topic", userModel);
        System.out.println("✅ Sent event: " + userModel);
    }
}
