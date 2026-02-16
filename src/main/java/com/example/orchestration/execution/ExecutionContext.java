package com.example.orchestration.execution;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class ExecutionContext {
    private final Map<String,Object> context=new HashMap<>();
    public void put(String key,Object value){
        context.put(key,value);
    }
    public Object get(String key){
        return context.get(key);
    }
    public Map<String,Object> getContext(){
        return context;
    }
    public void clear(){
        context.clear();
    }


}
