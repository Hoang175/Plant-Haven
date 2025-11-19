//package org.example.planthaven.entity;
//
//import jakarta.persistence.*;
//import lombok.*;
//import org.example.planthaven.enums.RefundStatus;
//import org.hibernate.annotations.CreationTimestamp;
//
//import java.time.LocalDateTime;
//
//@Entity
//@Table(name = "refund_requests")
//@Data
//@Builder
//@NoArgsConstructor
//@AllArgsConstructor
//public class RefundRequest {
//
//    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @Column(columnDefinition = "TEXT")
//    private String reason;
//
//    @Enumerated(EnumType.STRING)
//    private RefundStatus status = RefundStatus.PENDING;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "order_id")
//    private Order order;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "user_id")
//    private User user;
//
//    @CreationTimestamp
//    private LocalDateTime createdAt;
//}
