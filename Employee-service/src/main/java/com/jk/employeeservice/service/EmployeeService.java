package com.jk.employeeservice.service;

import com.jk.employeeservice.entity.Employee;
import com.jk.employeeservice.repository.EmployeeRepository;
import com.jk.employeeservice.response.AddressResponse;
import com.jk.employeeservice.response.EmployeeResponse;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ModelMapper mapper;

    @Autowired
    private RestTemplate restTemplate;

    public EmployeeResponse getEmployeeById(int id){

        Optional<Employee> employee = employeeRepository.findById(id);
        EmployeeResponse employeeResponse = mapper.map(employee,EmployeeResponse.class);

        AddressResponse addressResponse = restTemplate.getForObject("http://localhost:8081/address-service/address/{id}", AddressResponse.class, id);

        employeeResponse.setAddressResponse(addressResponse);

        return employeeResponse;

    }
}

