package com.Employee.Employee.Controller;

import com.Employee.Employee.Annotations.ValidateSchema;
import com.Employee.Employee.DTO.EmployeeDTO;
import com.Employee.Employee.Repository.EmployeeRepo;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@Validated
@RequestMapping("/api/emp")
public class EmployeeController {

    @PostMapping("/get")
    @ValidateSchema("schemas/employee-schema.json")
    public EmployeeDTO getEmployee(@RequestBody EmployeeDTO employeeDTO)
    {
        return employeeDTO;
    }

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello, AOP!";
    }


}
