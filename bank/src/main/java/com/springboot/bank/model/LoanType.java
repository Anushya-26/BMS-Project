package com.springboot.bank.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class LoanType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private double interest;

    @Column(nullable = false)
    private double max_amount;

    @Column(nullable = false)
    private double min_amount;

    @Column(nullable = false)
    private int  tensure;

    private boolean isActive = true;

}
