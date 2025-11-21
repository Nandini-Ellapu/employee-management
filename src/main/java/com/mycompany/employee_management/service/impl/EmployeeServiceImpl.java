package com.mycompany.employee_management.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;

import com.mycompany.employee_management.dto.EmployeeDTO;
import com.mycompany.employee_management.exception.ResourceNotFoundException;
import com.mycompany.employee_management.model.Employee;
import com.mycompany.employee_management.repository.EmployeeRepository;
import com.mycompany.employee_management.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ModelMapper modelMapper;

    private EmployeeDTO convertToDTO(Employee employee) {
        return modelMapper.map(employee, EmployeeDTO.class);
    }

    private Employee convertToEntity(EmployeeDTO employeeDTO) {
        return modelMapper.map(employeeDTO, Employee.class);
    }

    @Override
    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {
        Employee employee = convertToEntity(employeeDTO);
        Employee saved = employeeRepository.save(employee);
        return convertToDTO(saved);
    }

    @Override
    public EmployeeDTO getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with ID " + id));

        return convertToDTO(employee);
    }

    @Override
    public List<EmployeeDTO> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    public List<EmployeeDTO> searchEmployees(String keyword) {
        Pageable pageable = PageRequest.of(0, Integer.MAX_VALUE);
        Page<Employee> page = employeeRepository.searchEmployees(keyword, pageable);

        return page.getContent()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    public EmployeeDTO updateEmployee(Long id, EmployeeDTO updatedDTO) {
        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with ID " + id));

        existing.setName(updatedDTO.getName());
        existing.setEmail(updatedDTO.getEmail());
        existing.setDepartment(updatedDTO.getDepartment());
        existing.setSalary(updatedDTO.getSalary());

        Employee updated = employeeRepository.save(existing);

        return convertToDTO(updated);
    }

    @Override
    public void deleteEmployee(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with ID " + id));

        employeeRepository.delete(employee);
    }

    @Override
    public Page<EmployeeDTO> getEmployeesPage(int page, int size, String keyword) {
        Pageable pageable = PageRequest.of(page, size);

        Page<Employee> employeePage;

        if (keyword != null && !keyword.isEmpty()) {
            employeePage = employeeRepository.searchEmployees(keyword, pageable);
        } else {
            employeePage = employeeRepository.findAll(pageable);
        }

        return employeePage.map(this::convertToDTO);
    }
}
