package com.example.notification_service.entity;

import java.time.LocalDateTime;

import com.example.notification_service.domain.FailedEventStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "failed_events")
public class FailedEventEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;


	private String paymentReference;
	
	private String paylaod;
	
	private Integer retryCount;
	
	@Enumerated(EnumType.STRING)
	private  FailedEventStatus status;
	
	private String errorMessage;
	
	private LocalDateTime ceratedAt;
	
	private LocalDateTime updatedAt;
}
