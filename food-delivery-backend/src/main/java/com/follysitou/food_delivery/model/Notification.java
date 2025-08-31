package com.follysitou.food_delivery.model;

import com.follysitou.food_delivery.enums.NotificationChannel;
import com.follysitou.food_delivery.enums.NotificationType;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String content;

    @Enumerated(EnumType.STRING)
    private NotificationType notificationType;

    @Enumerated(EnumType.STRING)
    private NotificationChannel notificationChannel;

    private boolean read;

    private Long userId;

    private Long deviceId;

    private Date createdAt;
}
