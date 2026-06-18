package com.jk.employeeservice.controller;

import com.jk.employeeservice.EmployeeServiceApplication;
import com.jk.employeeservice.repository.EmployeeRepository;
import com.jk.employeeservice.response.EmployeeResponse;
import com.jk.employeeservice.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/employee/{id}")
    private ResponseEntity<EmployeeResponse> getEmployeeDetails(@PathVariable("id") int id){
        EmployeeResponse employeeResponse = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(employeeResponse);
//        return ResponseEntity.status(HttpStatus.OK).body(employeeResponse);
    }

}
