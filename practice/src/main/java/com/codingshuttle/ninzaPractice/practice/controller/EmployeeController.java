package com.codingshuttle.ninzaPractice.practice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codingshuttle.ninzaPractice.practice.dto.EmployeeDTO;
import com.codingshuttle.ninzaPractice.practice.service.EmployeeService;




@RestController
@RequestMapping("/employees")
public class EmployeeController {

   private final  EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }


    @GetMapping("/{id}")
    public EmployeeDTO getEmployeeById(@PathVariable("id") Long employeeId) {
        return  employeeService.getEmployeeById(employeeId);
    }
    @GetMapping
        public List<EmployeeDTO>getAllEmployees(){
        return employeeService.getAllEmployees();
        }
    
    @PostMapping
    public EmployeeDTO createNewEmployee(@RequestBody EmployeeDTO employeeDTO) {
        return employeeService.createNewEmployee(employeeDTO);
    }
    
    @DeleteMapping("/{id}")
    public boolean deleteEmployeeById(@PathVariable Long id){
        return employeeService.deleteEmployeeById(id);
    }
    
}
