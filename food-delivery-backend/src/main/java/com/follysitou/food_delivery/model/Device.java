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
@Table(name = "devices")
public class Device extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String deviceId;

    private String deviceType;

    private String deviceModel;

    private String osVersion;

    private String appVersion;

    private Date lastLogin;

    private boolean trustDevice;

    private String status;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;
}
