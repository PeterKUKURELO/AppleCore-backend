package com.cibertec.dawi.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "tb_customers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String firstName;

    @Column(length = 100)
    private String lastName;

    @Column(length = 100)
    private String email;

    @Column(length = 9)
    private String phone;

    @Column(length = 100)
    private String address;

    @Column
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(columnDefinition = "BIT(1) DEFAULT 1")
    private Boolean status = true;

    // Solo guardamos el ID del usuario como un Long, sin la relación con la entidad User.
    @Column(name = "user_id")
    private Long userId;
}
