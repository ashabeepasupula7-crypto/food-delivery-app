package com.ashabee.notification_service.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class KafkaConsumerService {

    @KafkaListener(topics = "notificationTopic", groupId = "notification-group")
    public void listenToOrderNotifications(String message) {
        log.info("🔔 Received Notification Event: {}", message);
        // Here you would typically integrate with an email provider (like SendGrid or JavaMailSender)
        // or an SMS provider (like Twilio) to send the actual notification to the user.
        log.info("📧 Simulating email dispatch to user regarding order status update...");
    }
}
