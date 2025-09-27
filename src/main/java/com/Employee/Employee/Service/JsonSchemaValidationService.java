package com.Employee.Employee.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.networknt.schema.*;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.Set;

@Service
public class JsonSchemaValidationService {
    private final ObjectMapper mapper;
    private final JsonSchema userSchema;

    public JsonSchemaValidationService(ObjectMapper mapper) throws Exception {
        this.mapper = mapper;
        try (InputStream is = new ClassPathResource("schemas/employee-schema.json").getInputStream()) {
            JsonSchemaFactory factory = JsonSchemaFactory.getInstance(SpecVersion.VersionFlag.V202012);
            this.userSchema = factory.getSchema(is);
        }
    }

    public Set<ValidationMessage> validateUser(JsonNode node) {
        return userSchema.validate(node);
    }
}
