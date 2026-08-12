package com.example.notification_service.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

import com.example.notification_service.events.PaymentCreatedEvent;
import com.example.notification_service.kafka.KafkaTopics;
import com.example.notification_service.service.NotificationService;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor

public class PaymentCreatedDLQConsumer {
	private static final Logger log = LoggerFactory.getLogger(PaymentCreatedDLQConsumer.class);
	
	private final NotificationService service;
	
	@KafkaListener(
			topics = KafkaTopics.PAYMENT_CREATED_DLT,
			groupId = "notification-dlt-group"
			)
	public void consumeFailedEvent(PaymentCreatedEvent event, Acknowledgment acknowledgment) {
		log.error("Received Failed Event from DLT:{}",event);
		service.saveFailedEvent(event, "Notification Processing Failed.");
		
		acknowledgment.acknowledge();
		log.info("DLT Event acknowledged : {}",event.getPaymentReference());
		
	}
;}
