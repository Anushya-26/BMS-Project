package com.springboot.bank.model;

import com.springboot.bank.enums.RepaymentMethod;
import com.springboot.bank.enums.Status;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.Date;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Repayment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Enumerated(EnumType.STRING)
    private RepaymentMethod repaymentMethod;

    @Column(nullable = false)
    private Date date;

    @Column(nullable = false)
    private double amountDue;

    @CreationTimestamp
    private Instant paidDate;

    private double amount_paid;

    @Enumerated(EnumType.STRING)
    private Status status;

    @ManyToOne
    @JoinColumn(name = "loan_application_id")
    private LoanApplication loanApplication;


}
