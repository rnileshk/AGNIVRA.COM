package com.agnivra.backend.email.service;

import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;

@Service
public class EmailTemplateService {

    public String loadTemplate(String templateName, Map<String, String> variables) {
        try {
            String path = "templates/" + templateName;

            InputStream inputStream = getClass()
                    .getClassLoader()
                    .getResourceAsStream(path);

            if (inputStream == null) {
                throw new RuntimeException("Email template not found: " + templateName);
            }

            String template = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);

            if (variables != null) {
                for (Map.Entry<String, String> entry : variables.entrySet()) {
                    String placeholder = "{{" + entry.getKey() + "}}";
                    String value = entry.getValue() == null ? "" : entry.getValue();
                    template = template.replace(placeholder, value);
                }
            }

            return template;

        } catch (Exception e) {
            throw new RuntimeException("Failed to load email template: " + templateName, e);
        }
    }
}