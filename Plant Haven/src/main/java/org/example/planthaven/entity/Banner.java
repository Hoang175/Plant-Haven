package org.example.planthaven.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.planthaven.enums.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "banners")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Banner {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String imageUrl;

    private String link;

    @Enumerated(EnumType.STRING)
    private BannerStatus status = BannerStatus.ACTIVE;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
