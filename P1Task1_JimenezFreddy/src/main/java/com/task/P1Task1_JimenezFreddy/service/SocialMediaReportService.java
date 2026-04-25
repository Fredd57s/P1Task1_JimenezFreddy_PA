package com.task.P1Task1_JimenezFreddy.service;

import com.task.P1Task1_JimenezFreddy.model.Report;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class SocialMediaReportService {

    private final NotificationService notificationService;

    @Autowired
    public SocialMediaReportService(@Qualifier("pushNotification") NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void processReport(Report report) {
        System.out.println("Procesando reporte ID: " + report.id() + " sobre el usuario: " + report.reportedUser());

        notificationService.sendNotification("Se ha procesado un reporte urgente para el usuario: " + report.reportedUser());
    }
}