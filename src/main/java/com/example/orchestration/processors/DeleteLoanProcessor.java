package com.example.orchestration.processors;

import com.example.orchestration.entities.LoanApp;
import com.example.orchestration.execution.ExecutionContext;
import com.example.orchestration.repositories.LoanAppRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("deleteLoanProcessor")
public class DeleteLoanProcessor implements Processor {

    @Autowired
    private LoanAppRepository repository;

    @Override
    public void process(ExecutionContext context) {

        String loanAppId = (String) context.get("loanAppId");

        LoanApp loan = repository.findByLoanAppId(loanAppId);

        if (loan == null) {
            throw new RuntimeException("Loan not found: " + loanAppId);
        }

        repository.delete(loan);

        context.put("response", "Loan deleted successfully");
    }
}
