package com.example.orchestration.validators;

import com.example.orchestration.execution.ExecutionContext;
import org.springframework.stereotype.Component;

@Component("mandatoryFieldValidator")
public class MandatoryFieldValidator implements Validator {

    @Override
    public void validate(ExecutionContext context) {

        if (context.get("loanAppId") == null)
            throw new RuntimeException("loanAppId is mandatory");
        if (context.get("requestedAmount") == null)
            throw new RuntimeException("requestedAmount is mandatory");

        if (context.get("borrowerId") == null)
            throw new RuntimeException("borrowerId is mandatory");
    }
}
