package com.example.notification_service.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.notification_service.domain.FailedEventStatus;
import com.example.notification_service.entity.FailedEventEntity;

public interface FailedEventRepository extends JpaRepository<FailedEventEntity, Long> {
	
	Optional<FailedEventEntity> findByPaymentReference ( String paymentReference);

	List<FailedEventEntity> findByStatus(FailedEventStatus status);
	
	Optional<FailedEventEntity> findByEventId(UUID eventId);
	
}
