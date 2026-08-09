package com.example.notification_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.notification_service.domain.FailedEventStatus;
import com.example.notification_service.entity.FailedEventEntity;

public interface FailedEventRepository extends JpaRepository<FailedEventEntity, Long> {

	List<FailedEventEntity> findByStatus(FailedEventStatus status);
}
