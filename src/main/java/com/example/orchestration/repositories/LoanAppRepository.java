package com.example.orchestration.repositories;

import com.example.orchestration.entities.LoanApp;
import com.example.orchestration.entities.LoanStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanAppRepository extends JpaRepository<LoanApp,Long> {

    LoanApp findByLoanAppId(String loanAppRepository);

    void deleteByLoanAppId(String loanAppId);

    boolean existsByBorrowerIdAndStatusNot(String borrowerId, LoanStatus status);}
