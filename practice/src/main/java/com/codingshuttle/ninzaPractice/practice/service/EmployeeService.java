package com.codingshuttle.ninzaPractice.practice.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.codingshuttle.ninzaPractice.practice.dto.EmployeeDTO;
import com.codingshuttle.ninzaPractice.practice.entity.EmployeeEntity;
import com.codingshuttle.ninzaPractice.practice.repository.EmployeeRepository;

@Service
public class EmployeeService {

  
final EmployeeRepository employeeRepository;
final ModelMapper modelMapper;


    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }
    public EmployeeDTO getEmployeeById(Long id){
        EmployeeEntity employeeEntity=employeeRepository.getById(id);
        return modelMapper.map(employeeEntity, EmployeeDTO.class);
    }
    public EmployeeDTO createNewEmployee(EmployeeDTO employeeDTO) {
        // TODO Auto-generated method stub
        EmployeeEntity employeeEntity = modelMapper.map(employeeDTO,EmployeeEntity.class);
        return modelMapper.map(employeeRepository.save(employeeEntity),EmployeeDTO.class);
        // throw new UnsupportedOperationException("Unimplemented method 'createNewEmployee'");
    }
    public List<EmployeeDTO> getAllEmployees() {
        // TODO Auto-generated method stub
       return  employeeRepository.findAll()
        .stream()
        .map(employeeEntity -> modelMapper.map(employeeEntity, EmployeeDTO.class))
        .collect(Collectors.toList());
        // throw new UnsupportedOperationException("Unimplemented method 'getAllEmployees'");
    }
    public boolean deleteEmployeeById(Long id) {
        boolean isPresent = employeeRepository.existsById(id);
        if(!isPresent) return false;
        employeeRepository.deleteById(id);
        return true;
        // TODO Auto-generated method stub
        // throw new UnsupportedOperationException("Unimplemented method 'deleteEmployeeById'");
    }
}
