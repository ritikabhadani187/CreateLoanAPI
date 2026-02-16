package com.example.orchestration.controllers;

import com.example.orchestration.OrchestrationApplication;
import com.example.orchestration.execution.ExecutionContext;
import com.example.orchestration.execution.OrchestrationFramework;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class APIGatewayController {

    @Autowired
    private OrchestrationFramework framework;

    @PostMapping
    public Object execute(@RequestBody Map<String, Object> request) {

        ExecutionContext context = new ExecutionContext();

        request.forEach(context::put);

        String serviceName = (String) request.get("serviceName");

        framework.execute(serviceName, context);

        return context.get("response");
    }
}
