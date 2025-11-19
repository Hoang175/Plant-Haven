package org.example.planthaven.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.planthaven.enums.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "bank_transfer_payments")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BankTransferPayment {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String transferImage;

    @Enumerated(EnumType.STRING)
    private BankTransferStatus status = BankTransferStatus.PENDING;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
