package com.example.orchestration.processors;

import com.example.orchestration.entities.LoanApp;
import com.example.orchestration.entities.LoanStatus;
import com.example.orchestration.execution.ExecutionContext;
import com.example.orchestration.repositories.LoanAppRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("updateLoanStatusProcessor")
public class UpdateLoanStatusProcessor implements Processor {

    @Autowired
    private LoanAppRepository repository;

    @Override
    public void process(ExecutionContext context) {


        String loanAppId = (String) context.get("loanAppId");
        String statusStr = (String) context.get("status");


        LoanApp loan = repository.findByLoanAppId(loanAppId);

        if (loan == null) {
            throw new RuntimeException("Loan Application not found for ID: " + loanAppId);
        }


        LoanStatus status;
        try {
            status = LoanStatus.valueOf(statusStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid Loan Status: " + statusStr);
        }


        loan.setStatus(status);


        repository.save(loan);


        context.put("response", "Loan status updated successfully");
    }
}
