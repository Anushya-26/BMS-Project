package com.springboot.bank.model;

import com.springboot.bank.enums.AdminRole;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Admin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private AdminRole role;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

}
