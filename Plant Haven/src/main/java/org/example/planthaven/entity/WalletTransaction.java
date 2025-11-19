package org.example.planthaven.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "wallet_transactions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WalletTransaction {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "wallet_id")
    private Wallet wallet;

    private Double amount;

    @Column(length = 30)
    private String type; // topup, payment, refund

    @Column(length = 30)
    private String method; // bank, system, order_refund

    private String description;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
