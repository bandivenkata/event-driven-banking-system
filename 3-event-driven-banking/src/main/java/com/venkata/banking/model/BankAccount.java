package com.venkata.banking.model;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity @Table(name = "bank_accounts")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class BankAccount {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true) private String accountNumber;
    @Column(nullable = false) private String ownerId;
    @Column(nullable = false) private String ownerName;
    @Enumerated(EnumType.STRING) private AccountType accountType;
    @Column(nullable = false, precision = 15, scale = 2) private BigDecimal balance;
    @Enumerated(EnumType.STRING) private AccountStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    @PrePersist protected void onCreate() { createdAt = LocalDateTime.now(); status = AccountStatus.ACTIVE; }
    @PreUpdate protected void onUpdate() { updatedAt = LocalDateTime.now(); }
}
