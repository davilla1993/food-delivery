package com.follysitou.food_delivery.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "feedbacks")
public class Feedback extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String comment;

    private double rating;

    private Date feedbackDate;

    private Long userId;

    private Long restaurantId;

    private Long orderId;

    private Long deliveryId;
}
