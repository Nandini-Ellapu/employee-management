package com.mycompany.employee_management.service;
import org.springframework.data.domain.Page;

import java.util.List;
import com.mycompany.employee_management.dto.EmployeeDTO;

public interface EmployeeService {

    EmployeeDTO createEmployee(EmployeeDTO employeeDTO);

    EmployeeDTO getEmployeeById(Long id);

    List<EmployeeDTO> getAllEmployees();

    EmployeeDTO updateEmployee(Long id, EmployeeDTO updatedDTO);

    void deleteEmployee(Long id);

    // ⭐ Added for Search & Filter
    List<EmployeeDTO> searchEmployees(String keyword);
    Page<EmployeeDTO> getEmployeesPage(int page, int size, String keyword);

}


