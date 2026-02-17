package com.example.orchestration.processors;

import com.example.orchestration.entities.LoanApp;
import com.example.orchestration.entities.LoanStatus;
import com.example.orchestration.execution.ExecutionContext;
import com.example.orchestration.processors.Processor;
import com.example.orchestration.repositories.LoanAppRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("createLoanAppProcessor")
public class CreateLoanAppProcessor implements Processor {

    @Autowired
    private LoanAppRepository repository;

    public void process(ExecutionContext context) {
        LoanApp loan = new LoanApp();
        loan.setLoanAppId((String) context.get("loanAppId"));
        loan.setBorrowerId((String) context.get("borrowerId"));
        loan.setRequestedAmount(
                Double.valueOf(context.get("requestedAmount").toString()));
        loan.setStatus(LoanStatus.CREATED);

        repository.save(loan);

        context.put("response", "Loan Application Created");

    }
}
