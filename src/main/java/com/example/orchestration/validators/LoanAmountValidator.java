package com.example.orchestration.validators;

import com.example.orchestration.entities.LoanApp;
import com.example.orchestration.execution.ExecutionContext;
import com.example.orchestration.validators.Validator;
import org.springframework.stereotype.Component;
@Component("loanAmountValidator")
public class LoanAmountValidator implements Validator {

    @Override
    public void validate(ExecutionContext context) {
        Object requestedAmountObj = context.get("requestedAmount");
        if (requestedAmountObj == null) {
            throw new RuntimeException("Requested amount is missing in request");
        }

        double requestedAmount;
        try {
            requestedAmount = Double.parseDouble(requestedAmountObj.toString());
        } catch (NumberFormatException e) {
            throw new RuntimeException("Requested amount must be a number");
        }

        if (requestedAmount <= 0) {
            throw new RuntimeException("Requested amount must be greater than zero");
        }
    }
}
