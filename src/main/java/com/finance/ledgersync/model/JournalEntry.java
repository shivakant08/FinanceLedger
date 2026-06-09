package com.finance.ledgersync.model;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "journal_entries")
@Data
public class JournalEntry{
    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    private UUID id;

    private String description;

    @Column(name ="posted_at", nullable = false)
    private LocalDateTime postedAt = LocalDateTime.now();
    
    @Enumerated(EnumType.STRING)
    private TransactionStatus status;

}

enum TransactionStatus{
    PENDING, UNRECONCILED, RECONCILED
}