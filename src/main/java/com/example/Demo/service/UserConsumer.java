package com.example.Demo.service;

import com.example.Demo.Repo.UserRepo;
import com.example.Demo.model.UserModel;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class UserConsumer {

    @Autowired
    private UserRepo userRepository;

    private final ObjectMapper mapper = new ObjectMapper();

    // Make sure value-deserializer in properties is StringDeserializer
    @KafkaListener(topics = "test-topic-2", groupId = "my-group")
    public void consume(String message) {
        System.out.println("📩 Received payload: " + message);

        try {
            // try parse to UserModel
            UserModel user = mapper.readValue(message, UserModel.class);
            userRepository.save(user);
            System.out.println("💾 Saved to DB: " + user);
        } catch (Exception e) {
            // not a UserModel JSON -> just print raw
            System.out.println("⚠ Non-UserModel message received: " + message);
        }
    }
}