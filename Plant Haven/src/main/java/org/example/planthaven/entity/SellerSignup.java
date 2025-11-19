package org.example.planthaven.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "seller_signup")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SellerSignup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String shopName;

    private String ownerName;

    private String phone;

    private String status;
}
