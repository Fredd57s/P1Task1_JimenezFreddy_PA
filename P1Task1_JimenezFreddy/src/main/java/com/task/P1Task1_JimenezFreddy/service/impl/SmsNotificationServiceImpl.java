package com.task.P1Task1_JimenezFreddy.service.impl;

import com.task.P1Task1_JimenezFreddy.service.NotificationService;
import org.springframework.stereotype.Service;

@Service("smsNotification")
public class SmsNotificationServiceImpl implements NotificationService {

    @Override
    public void sendNotification(String message) {
        System.out.println("[SMS ENVIADO] " + message);
    }
}
