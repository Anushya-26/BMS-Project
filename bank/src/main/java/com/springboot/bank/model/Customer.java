package com.springboot.bank.model;

import com.springboot.bank.enums.KycsStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private LocalDate dob;

    @Column(nullable = false)
    private String occupation;

    @Column(nullable = false, unique = true)
    private String pan;

    @Column(nullable = false, unique = true)
    private String aathar;

    @Column(nullable = false)
    private KycsStatus kycs;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "approved_by")
    private Employee approvedBy;

    @ManyToOne
    @JoinColumn(name = "branch_id")
    private Branch branch;


}
