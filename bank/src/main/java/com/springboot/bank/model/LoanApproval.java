package com.springboot.bank.model;

import com.springboot.bank.enums.Status;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class LoanApproval {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private double sanctionAmount;

    @Column(nullable = false)
    private double interest;

    @CreationTimestamp
    private Instant approvalDate;

    @Enumerated(EnumType.STRING)
    private Status status;

    private String remarks;

    @ManyToOne
    @JoinColumn(name = "loan_application_id")
    private LoanApplication loanApplication;

    @ManyToOne
    @JoinColumn(name = "admin_id")
    private Admin admin;

}
