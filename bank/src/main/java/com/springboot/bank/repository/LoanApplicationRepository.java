package com.springboot.bank.repository;

import com.springboot.bank.model.LoanApplication;
import com.springboot.bank.model.LoanApproval;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface LoanApplicationRepository extends JpaRepository<LoanApplication, Long> {

    List<LoanApplication> findByCustomerId(Long customerId);

    List<LoanApplication> findByLoanTypeId(Long loanTypeId);


    @Query("""
select count(l) from LoanApplication l
""")
    Long countById();

    @Query("""
SELECT la 
FROM LoanApplication la 
WHERE la.customer.user.username = ?1
""")
    List<LoanApplication> getByUsername(String username);

    List<LoanApplication> findAllByIsActiveTrue(Pageable pageable);

    Long countByIsActiveTrue();

}