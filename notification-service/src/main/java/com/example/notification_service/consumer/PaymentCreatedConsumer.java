package com.example.notification_service.consumer;

import org.springframework.kafka.annotation.KafkaListener;

import org.springframework.stereotype.Component;

import com.example.notification_service.entity.ProcessedEventEntity;
import com.example.notification_service.events.PaymentCreatedEvent;
import com.example.notification_service.kafka.KafkaTopics;
import com.example.notification_service.repository.FailedEventRepository;
import com.example.notification_service.repository.ProcessedEventRepository;
import com.example.notification_service.service.NotificationService;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

import javax.management.RuntimeErrorException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.kafka.support.Acknowledgment;

@Component
@AllArgsConstructor
public class PaymentCreatedConsumer {
	
	private final NotificationService notificationService;
	
	private final ProcessedEventRepository repo;
	
	private static final Logger log = LoggerFactory.getLogger(PaymentCreatedConsumer.class);
	
	@KafkaListener(
			topics = KafkaTopics.PAYMENT_CREATED
			)
	public void consume(PaymentCreatedEvent event,Acknowledgment acknowledgment) {
		log.info("========== KAFKA EVENT RECEIVED ==========");
		log.info("Event ID: {}", event.getEventId());
		if(repo.existsByEventId(event.getEventId())) {
			log.info("Event already processed: {}",event.getEventId());
			acknowledgment.acknowledge();
			return;
			
		}
		log.info("========== NEW EVENT ==========");
		log.info("Processing event: {}", event.getEventId());

		
		notificationService.sendEmail(event); 
		
		log.info("Email successfully processed for event: {}", event.getEventId());

		ProcessedEventEntity processed = new ProcessedEventEntity();
		processed.setEventId(event.getEventId());
		processed.setProcessedAt(LocalDateTime.now());
		repo.save(processed);
		
		log.info("Event {} saved as processed", event.getEventId());

		acknowledgment.acknowledge();
		
		log.info("Offset Committed Sucessfully");
	
	}
	
	@KafkaListener(topics = KafkaTopics.PAYMENT_CREATED_DLT,
			groupId = "notification-dlt-group"
			)
	public void consumePaymentCreatedDLQ(PaymentCreatedEvent event) {
		log.error("Received Failed Event from DLT: {}",event);;
	}
	
}
