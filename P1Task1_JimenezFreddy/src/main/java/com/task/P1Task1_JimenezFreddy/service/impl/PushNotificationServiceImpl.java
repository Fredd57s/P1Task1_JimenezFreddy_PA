package com.task.P1Task1_JimenezFreddy.service.impl;

import com.task.P1Task1_JimenezFreddy.service.NotificationService;
import org.springframework.stereotype.Service;

@Service("pushNotification")
public class PushNotificationServiceImpl implements NotificationService {

    @Override
    public void sendNotification(String message) {
        System.out.println("[PUSH ENVIADO] " + message);
    }
}