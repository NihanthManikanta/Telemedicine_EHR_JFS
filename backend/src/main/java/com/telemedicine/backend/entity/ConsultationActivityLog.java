package com.telemedicine.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "consultation_activity_logs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConsultationActivityLog {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "consultation_id", nullable = false)
    private Consultation consultation;
    
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Column(nullable = false)
    private String activity;
    
    @Column(name = "activity_time", nullable = false)
    private LocalDateTime activityTime;
    
    @Column(length = 500)
    private String details;
    
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        if (activityTime == null) {
            activityTime = LocalDateTime.now();
        }
        createdAt = LocalDateTime.now();
    }
}
