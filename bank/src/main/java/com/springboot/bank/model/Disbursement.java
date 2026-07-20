package com.springboot.bank.model;

import com.springboot.bank.enums.DisbursePaymentMethod;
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
public class Disbursement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @CreationTimestamp
    private Instant date;

    @Column(nullable = false)
    private double amount;

    @Enumerated(EnumType.STRING)
    private DisbursePaymentMethod paymentMethod;

    @ManyToOne
    @JoinColumn(name = "loan_approval_id")
    private LoanApproval loanApproval;

}
