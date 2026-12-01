package com.rahul.profileDemo.controller;

import com.rahul.profileDemo.notification.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("test/api")
public class DemoController {

    @Value("${app.welcome.message}")
    private String message;

    @Value("${app.welcome.users}")
    private List<String> users;

    @Autowired
    NotificationService notificationService;

    @GetMapping("/greet")
    public ResponseEntity<String> greet()
    {
        System.out.println(users);
        return ResponseEntity.ok(message);

    }

    @GetMapping("/notification")
    public ResponseEntity<String> notification(){
        String msg = String.valueOf(notificationService.notification());
        return ResponseEntity.ok(msg);

    }


}
