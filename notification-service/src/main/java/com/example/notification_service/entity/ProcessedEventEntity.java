package com.example.notification_service.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "processed_events", 
uniqueConstraints = {
@UniqueConstraint(name = "uk_processed_event_id",columnNames = "eventId")
}
)

@Getter
@Setter
@NoArgsConstructor
public class ProcessedEventEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private UUID eventId;
	private LocalDateTime processedAt;

}
