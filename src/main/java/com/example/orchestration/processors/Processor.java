package com.example.orchestration.processors;

import com.example.orchestration.execution.ExecutionContext;

public interface Processor {
    void process(ExecutionContext context);
}
