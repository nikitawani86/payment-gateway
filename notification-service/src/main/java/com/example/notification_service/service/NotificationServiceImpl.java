package com.example.notification_service.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.example.notification_service.domain.FailedEventStatus;
import com.example.notification_service.entity.FailedEventEntity;
import com.example.notification_service.events.PaymentCreatedEvent;
import com.example.notification_service.repository.FailedEventRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.AllArgsConstructor;

/*
 * @Service : Create an object(bean) of this class and manage it
 * 
 * why implements NotificationSerivice: Its programming interface and its core object-oriented design principle
 */
@Service
@AllArgsConstructor
public class NotificationServiceImpl implements NotificationService {

	private static final Logger log = LoggerFactory.getLogger(NotificationServiceImpl.class);

	private final FailedEventRepository repo;
	private final ObjectMapper mapper;

	@Override
	public void sendPaymentSuccessNotification(PaymentCreatedEvent event) {

		// TODO Auto-generated method stub
		System.out.println("===============================");
		System.out.println("PAYMENT SUCCESS NOTIFICATION");
		System.out.println("Payment Reference: " + event.getPaymentReference());
		System.out.println("Merchant Reference: " + event.getMerchantReference());
		System.out.println("Amount: " + event.getAmount());
		System.out.println("Currency: " + event.getCurrency());
		System.out.println("Payment Method: " + event.getPaymentMethod());
		System.out.println("Created At: " + event.getCreatedAt());
		System.out.println("==============================");

	}

	@Override
	public void sendEmail(PaymentCreatedEvent event) {
		// TODO Auto-generated method stub
		log.info("Email sent: {}", event.getPaymentReference());
	}

	@Override
	public void saveFailedEvent(PaymentCreatedEvent event, String errorMessage) {
		// TODO Auto-generated method stub
		try {

			// Convert java object into JSON

			String payload = mapper.writeValueAsString(event);
			Optional<FailedEventEntity> existingEvent = repo.findByEventId(event.getEventId());
			FailedEventEntity failedEvent;
			if (existingEvent.isPresent()) {
				//Event already exists -> Update the existing record 
				failedEvent = existingEvent.get();
	
				failedEvent.setStatus(FailedEventStatus.FAILED);
				failedEvent.setErrorMessage(errorMessage);
				failedEvent.setCeratedAt(LocalDateTime.now());
				failedEvent.setUpdatedAt(LocalDateTime.now());
			}
			else {
				//Create the new event
				 failedEvent = new FailedEventEntity();
				 failedEvent.setPaymentReference(event.getPaymentReference().toString());
					failedEvent.setPaylaod(payload);
					failedEvent.setRetryCount(0);
					failedEvent.setStatus(FailedEventStatus.FAILED);
					failedEvent.setErrorMessage(errorMessage);
					failedEvent.setCeratedAt(LocalDateTime.now());
					failedEvent.setUpdatedAt(LocalDateTime.now());
					 log.info("New failed event saved: {}",
			                    event.getEventId());
			}
			
			repo.save(failedEvent);

		} catch (JsonProcessingException e) {
			throw new RuntimeException("Failed to convert PaymentCreatedEvent to JSON");
		}
	}

	@Override
	public List<FailedEventEntity> getFailedEvents() {
		// TODO Auto-generated method stub
		return null;

	}

	@Override
	public void markAsSuccess(FailedEventEntity failedEvent) {
		// TODO Auto-generated method stub

	}

	@Override
	public void incrementRetryCount(FailedEventEntity entity) {
		// TODO Auto-generated method stub

	}

}
