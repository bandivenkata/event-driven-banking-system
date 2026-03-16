package com.venkata.banking.model;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity @Table(name = "transactions")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Transaction {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, unique = true) private String transactionId;
    @Column(nullable = false) private String fromAccountNumber;
    private String toAccountNumber;
    @Enumerated(EnumType.STRING) private TransactionType type;
    @Column(nullable = false, precision = 15, scale = 2) private BigDecimal amount;
    private String description;
    @Enumerated(EnumType.STRING) private TransactionStatus status;
    private LocalDateTime createdAt;
    @PrePersist protected void onCreate() { createdAt = LocalDateTime.now(); status = TransactionStatus.PENDING; }
}
