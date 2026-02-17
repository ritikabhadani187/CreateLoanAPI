 package com.example.orchestration.validators;

import com.example.orchestration.entities.LoanStatus;
import com.example.orchestration.execution.ExecutionContext;
import com.example.orchestration.repositories.LoanAppRepository;
import com.example.orchestration.validators.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;



@Component("duplicateLoanValidator")
public class DuplicateLoanValidator implements Validator {

    @Autowired
    private LoanAppRepository repository;

    @Override
    public void validate(ExecutionContext context) {
        String borrowerId = (String) context.get("borrowerId");
        if (borrowerId == null || borrowerId.isEmpty()) {
            throw new RuntimeException("BorrowerId is missing");
        }

        boolean hasActiveLoan = repository.existsByBorrowerIdAndStatusNot(borrowerId, LoanStatus.CANCELLED);
        if (hasActiveLoan) {
            throw new RuntimeException("Borrower already has an active loan");
        }
    }
}
