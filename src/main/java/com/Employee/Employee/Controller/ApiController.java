package com.Employee.Employee.Controller;

import com.Employee.Employee.DTO.EmployeeDTO;
import com.Employee.Employee.Service.JsonSchemaValidationService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.networknt.schema.ValidationMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RestController
@RequestMapping("/emp")
public class ApiController {

    @Autowired
    private  ObjectMapper mapper;
    @Autowired
    private  JsonSchemaValidationService validator;



    @PostMapping
    public ResponseEntity<?> create(@RequestBody String body) throws Exception {
        JsonNode node = mapper.readTree(body);
//        Set<ValidationMessage> errors = validator.validateUser(node);
//        if (!errors.isEmpty()) {
//            return ResponseEntity.badRequest().body(errors);
//        }
        EmployeeDTO user = mapper.treeToValue(node, EmployeeDTO.class);
        // proceed with service call
        return ResponseEntity.ok().build();
    }




}
