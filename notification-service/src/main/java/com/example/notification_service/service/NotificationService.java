package com.example.notification_service.service;

import java.util.List;

import com.example.notification_service.entity.FailedEventEntity;
import com.example.notification_service.events.PaymentCreatedEvent;

/*
 * Consumer should depend on abstraction not an implementation 
 */

public interface NotificationService {
	void sendPaymentSuccessNotification(PaymentCreatedEvent event);
	
	void sendEmail(PaymentCreatedEvent event);
	
	
	void saveFailedEvent(
			PaymentCreatedEvent event,
			String errorMessage
			);
	
	List<FailedEventEntity> getFailedEvents();
	
	void markAsSuccess(FailedEventEntity failedEvent);
	
	void incrementRetryCount (FailedEventEntity entity);
	
	
}
