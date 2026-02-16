package com.example.orchestration.repositories;

import com.example.orchestration.entities.LoanApp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface LoanAppRepository extends JpaRepository<LoanApp,Long> {

    Optional<LoanApp> findByLoanAppId(Long loanAppId);
}
