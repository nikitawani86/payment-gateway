package com.example.notification_service.scheduler;

import java.time.LocalDateTime;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.notification_service.domain.FailedEventStatus;
import com.example.notification_service.entity.FailedEventEntity;
import com.example.notification_service.events.PaymentCreatedEvent;
import com.example.notification_service.kafka.KafkaTopics;
import com.example.notification_service.repository.FailedEventRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class FailedEventRetryScheduler {
	
	private static final Logger log = LoggerFactory.getLogger(FailedEventRetryScheduler.class);
	
	private final FailedEventRepository repo;
	private final ObjectMapper objectMapper;
	private final KafkaTemplate<String, PaymentCreatedEvent> kafkaTemplate;
	
	@Scheduled(fixedDelay = 30000)
	public void retryFailedEvents() {
		log.info("Checking for failed Events");
		
		List<FailedEventEntity> failedEvents = repo.findByStatus(FailedEventStatus.FAILED);
		log.info("Found {} failed Events ",failedEvents);
		
		for(FailedEventEntity entity : failedEvents) {
			try {
				PaymentCreatedEvent event = objectMapper.readValue(entity.getPaylaod(), PaymentCreatedEvent.class);
				log.info("Reprocessing failed Events: {}",event.getPaymentReference());
				
				//Publish and wait for kafka event
				kafkaTemplate.send(KafkaTopics.PAYMENT_CREATED,event).get();
				
				//kafka accepted the message
				entity.setRetryCount(entity.getRetryCount()+1);
				
				entity.setStatus(FailedEventStatus.SUCCESS);
				entity.setUpdatedAt(LocalDateTime.now());
				repo.save(entity);
				
				log.info("Event Sucessfully processed :{}",entity.getPaymentReference());
				
				
				
			}catch(Exception e) {
				//Retry attemp failed
				entity.setRetryCount(entity.getRetryCount()+1);
				entity.setStatus(FailedEventStatus.FAILED);
				entity.setErrorMessage(e.getMessage());
				entity.setUpdatedAt(LocalDateTime.now());
				repo.save(entity);
				
				log.error("Failed to reprocess event: {}",entity.getId());
				
				
			}
		}
	}
	
	

}
