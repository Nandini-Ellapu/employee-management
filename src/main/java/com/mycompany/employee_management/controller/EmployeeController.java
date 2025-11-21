package com.mycompany.employee_management.controller;

import com.mycompany.employee_management.dto.EmployeeDTO;
import com.mycompany.employee_management.response.ApiResponse;
import com.mycompany.employee_management.response.ApiResponsePage;
import com.mycompany.employee_management.service.EmployeeService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // ----------------------- CREATE -----------------------
    @PostMapping
    public ResponseEntity<ApiResponse<EmployeeDTO>> createEmployee(
            @Valid @RequestBody EmployeeDTO employeeDTO) {

        EmployeeDTO saved = employeeService.createEmployee(employeeDTO);

        return ResponseEntity.ok(
                new ApiResponse<>("success", "Employee created successfully", saved)
        );
    }

    // ----------------------- GET BY ID -----------------------
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeDTO>> getById(@PathVariable Long id) {

        EmployeeDTO emp = employeeService.getEmployeeById(id);

        return ResponseEntity.ok(
                new ApiResponse<>("success", "Employee fetched successfully", emp)
        );
    }

    // ----------------------- GET ALL -----------------------
    @GetMapping
    public ResponseEntity<ApiResponse<List<EmployeeDTO>>> getAll() {

        List<EmployeeDTO> list = employeeService.getAllEmployees();

        return ResponseEntity.ok(
                new ApiResponse<>("success", "Employees retrieved successfully", list)
        );
    }

    // ----------------------- UPDATE -----------------------
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeDTO>> update(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeDTO employeeDTO) {

        EmployeeDTO updated = employeeService.updateEmployee(id, employeeDTO);

        return ResponseEntity.ok(
                new ApiResponse<>("success", "Employee updated successfully", updated)
        );
    }

    // ----------------------- DELETE -----------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) {

        employeeService.deleteEmployee(id);

        return ResponseEntity.ok(
                new ApiResponse<>("success", "Employee deleted successfully", null)
        );
    }

    // ----------------------- PAGINATION + SEARCH -----------------------
    @GetMapping("/page")
    public ResponseEntity<ApiResponsePage<List<EmployeeDTO>>> getPagedEmployees(
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam(required = false) String keyword) {

        Page<EmployeeDTO> empPage = employeeService.getEmployeesPage(page, size, keyword);

        ApiResponsePage<List<EmployeeDTO>> response = new ApiResponsePage<>(
                "success",
                "Employees fetched successfully",
                empPage.getContent(),
                empPage.getNumber(),
                empPage.getTotalPages()
        );

        return ResponseEntity.ok(response);
    }
}