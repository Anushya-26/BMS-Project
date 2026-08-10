package com.springboot.bank.repository;

import com.springboot.bank.enums.Status;
import com.springboot.bank.model.LoanApproval;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface LoanApprovalRepository extends JpaRepository<LoanApproval, Long> {

    List<LoanApproval> findByAdminId(Long adminId);

    Optional<LoanApproval> findByLoanApplicationId(Long loanApplicationId);


    List<LoanApproval> findByStatus(Status status);

   @Query("""
           select l 
           from LoanApproval l
           where l.status = "PROCESSING" 
           """)
    List<LoanApproval> fetchPendingApproval(Pageable pageable);

   @Query("""
    select count(l) from LoanApproval l
    where l.status = ?1
""")
    Long countByStatus(Status status);

    @Query("""
           select l 
           from LoanApproval l
           where l.status = "SUCCESS" 
           """)
    List<LoanApproval> fetchApprovedLoan(Pageable pageable);
}