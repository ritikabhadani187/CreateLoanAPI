package com.example.orchestration.validators;

import com.example.orchestration.execution.ExecutionContext;

public interface Validator {
    void validate(ExecutionContext context);
}
