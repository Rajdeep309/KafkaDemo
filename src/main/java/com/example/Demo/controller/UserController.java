package com.example.Demo.controller;

import com.example.Demo.model.UserModel;
import com.example.Demo.service.UserProducer;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserProducer producer;

    public UserController(UserProducer producer) {
        this.producer = producer;
    }

    // This SAME API can send ANY type of data now
    @PostMapping
    public String sendUser(@RequestBody Object data) {
        producer.send(data);
        return "Message sent successfully!";
    }
}
