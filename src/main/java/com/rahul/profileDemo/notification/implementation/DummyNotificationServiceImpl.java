package com.rahul.profileDemo.notification.implementation;

import com.rahul.profileDemo.notification.NotificationService;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Profile({"staging", "default"})
@Service
public class DummyNotificationServiceImpl implements NotificationService {

    @Override
    public String notification() {
         return "Testing notification no service called actually....";

    }
}
