package com.follysitou.food_delivery.model;

import com.follysitou.food_delivery.enums.UserType;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
public class User extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "username", nullable = false, unique = true)
    private String username;

    private String firstName;

    private String lastName;

    @Column(name = "gender", length = 10)
    private String gender;

    private Date dateOfBirth;

    private String email;

    private String phoneNumber;

    private String address;

    @Enumerated(EnumType.STRING)
    private UserType userType;

    private String status;
}
