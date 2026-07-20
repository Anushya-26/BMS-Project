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

    @Enumerated(EnumType.STRING)
    private AdminRole adminRole;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;


}
