package com.example.Demo.service;


import com.example.Demo.Repo.UserRepo;
import com.example.Demo.model.UserModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class UserConsumer {

    @Autowired
    private UserRepo userRepository;

    @KafkaListener(topics = "test-topic",groupId = "my-group")
    public void consume(UserModel userModel) {
        System.out.println("user recieved " + userModel);
        UserModel model = userRepository.save(userModel);
        System.out.println("user recieved " + userModel +" "+model );
    }
}
