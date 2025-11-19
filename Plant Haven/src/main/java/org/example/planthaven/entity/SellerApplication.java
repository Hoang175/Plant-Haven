package org.example.planthaven.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.time.LocalDate;

@Entity
@Table(name = "seller_application")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SellerApplication {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate contractExpiryDate;

    private Integer contractMonths;

    private String cvImage;

    @Column(length = 30)
    private String status; // PENDING, APPROVED etc - can be made enum if wanted

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
