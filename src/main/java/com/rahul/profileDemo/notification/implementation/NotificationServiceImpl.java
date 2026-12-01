package com.rahul.profileDemo.notification.implementation;

import com.rahul.profileDemo.notification.NotificationService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("prod")
@Service
public class NotificationServiceImpl implements NotificationService {
    @Override
    public String notification() {
        return "production Notification Service Called....";
    }
}
