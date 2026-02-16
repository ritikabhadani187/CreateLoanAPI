package com.example.orchestration.execution;

import com.example.orchestration.processors.Processor;
import com.example.orchestration.validators.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

@Component
public class OrchestrationFramework {

    @Autowired
    private ApplicationContext applicationContext;

    public void execute(String serviceName, ExecutionContext context) {

        try {

            File file = new ClassPathResource("deploy/ServiceOrchestration.xml").getFile();
            DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            Document doc = builder.parse(file);

            NodeList requests = doc.getElementsByTagName("Request");

            for (int i = 0; i < requests.getLength(); i++) {

                Element request = (Element) requests.item(i);

                if (request.getAttribute("name").equals(serviceName)) {

                    // 🔹 Run Validators
                    NodeList validators = request.getElementsByTagName("Validator");
                    for (int j = 0; j < validators.getLength(); j++) {

                        Element val = (Element) validators.item(j);
                        String beanName = val.getAttribute("bean");

                        Validator validator =
                                (Validator) applicationContext.getBean(beanName);

                        validator.validate(context);
                    }

                    // 🔹 Run Processors
                    NodeList processors = request.getElementsByTagName("Processor");
                    for (int j = 0; j < processors.getLength(); j++) {

                        Element proc = (Element) processors.item(j);
                        String beanName = proc.getAttribute("bean");

                        Processor processor =
                                (Processor) applicationContext.getBean(beanName);

                        processor.process(context);
                    }
                }
            }

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
