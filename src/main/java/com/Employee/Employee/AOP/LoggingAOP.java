package com.Employee.Employee.AOP;

import com.Employee.Employee.Service.JsonSchemaValidationService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.networknt.schema.ValidationMessage;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.ErrorResponse;

import java.util.Arrays;
import java.util.Set;

@Aspect
@Component
public class LoggingAOP {

    @Autowired
    private JsonSchemaValidationService jsonSchemaValidationService;

    @Around("execution(* com.Employee.Employee.Controller.*.*(..))")
    public Object Logging(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("Method called: " + joinPoint.getSignature().getName());
        System.out.println("Arguments: " + Arrays.toString(joinPoint.getArgs()));

        ObjectMapper objectMapper = new ObjectMapper();

        Object[] args = joinPoint.getArgs();

        if(args !=null && joinPoint.getArgs().length>0)
        {
            Object firstArg = args[0];
            JsonNode jsonNode;
            if (firstArg instanceof String) {
                // Parse the JSON string into a JsonNode
                jsonNode = objectMapper.readTree((String) firstArg);
            } else {
                // Handle if it's already an object
                jsonNode = objectMapper.valueToTree(firstArg);
            }
            System.out.println("JSON: "+jsonNode);

            Set<ValidationMessage> validationMessages = jsonSchemaValidationService.validateUser(jsonNode);

            if (!validationMessages.isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(validationMessages);
            }
        }

        return joinPoint.proceed();
    }
    

}
