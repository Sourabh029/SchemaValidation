package com.Employee.Employee.AOP;

import com.Employee.Employee.DTO.EmployeeDTO;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.networknt.schema.JsonSchema;
import com.networknt.schema.JsonSchemaFactory;
import com.networknt.schema.SpecVersion;
import com.networknt.schema.ValidationMessage;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import com.Employee.Employee.Annotations.ValidateSchema;
import java.io.IOException;
import java.io.InputStream;
import java.util.Set;

@Aspect
@Component
public class JsonSchemaValidationAspect {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Before("execution(* com.Employee.Employee.Controller.*.*(..)) && args(employeeDTO,..)")
    public void validateJson(EmployeeDTO employeeDTO) throws Exception {
        // Convert DTO to JsonNode
        JsonNode jsonNode = objectMapper.valueToTree(employeeDTO);

        // Load schema (place employee-schema.json under src/main/resources/schemas/)
        InputStream schemaStream =
                new ClassPathResource("schemas/employee-schema.json").getInputStream();
        JsonNode schemaNode = objectMapper.readTree(schemaStream);

        JsonSchema schema = JsonSchemaFactory.getInstance().getSchema(schemaNode);

        JsonSchemaFactory schemaFactory = JsonSchemaFactory.getInstance(SpecVersion.VersionFlag.V7);
        JsonSchema schema_ = schemaFactory.getSchema(schemaNode);

        // Validate
        Set<ValidationMessage> errors = schema_.validate(jsonNode);

        if (!errors.isEmpty()) {
            throw new IllegalArgumentException("Validation failed: " + errors);
        }
    }

}
