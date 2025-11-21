package com.mycompany.employee_management.controller;

import com.mycompany.employee_management.dto.EmployeeDTO;
import com.mycompany.employee_management.response.ApiResponsePage;
import com.mycompany.employee_management.response.ApiResponseSingle;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class EmployeeViewController {

    @Autowired
    private RestTemplate restTemplate;

    private final String BASE_URL = "http://host.docker.internal:9090/api/employees";

    @GetMapping("/employees")
    public String viewEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(required = false) String keyword,
            Model model) {

        String url = BASE_URL + "/page?page=" + page + "&size=" + size;

        if (keyword != null && !keyword.isEmpty()) {
            url += "&keyword=" + keyword;
        }

        ResponseEntity<ApiResponsePage<List<EmployeeDTO>>> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<ApiResponsePage<List<EmployeeDTO>>>() {}
                );

        ApiResponsePage<List<EmployeeDTO>> body = response.getBody();

        model.addAttribute("employees", body.getData());
        model.addAttribute("currentPage", body.getCurrentPage());
        model.addAttribute("totalPages", body.getTotalPages());
        model.addAttribute("keyword", keyword);

        return "employees";
    }

    @GetMapping("/employees/add")
    public String addEmployeeForm(Model model) {
        model.addAttribute("employee", new EmployeeDTO());
        return "add-employee";
    }

    @PostMapping("/employees/add")
    public String saveEmployee(
            @Valid @ModelAttribute("employee") EmployeeDTO employeeDTO,
            BindingResult result,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "add-employee";
        }

        restTemplate.postForObject(BASE_URL, employeeDTO, ApiResponseSingle.class);

        redirectAttributes.addFlashAttribute("success", "Employee added successfully!");
        return "redirect:/employees";
    }

    @GetMapping("/employees/edit/{id}")
    public String editEmployeeForm(@PathVariable Long id, Model model) {

        ApiResponseSingle resp =
                restTemplate.getForObject(BASE_URL + "/" + id, ApiResponseSingle.class);

        model.addAttribute("employee", resp.getData());
        return "edit-employee";
    }

    @PostMapping("/employees/update")
    public String updateEmployee(
            @Valid @ModelAttribute("employee") EmployeeDTO employeeDTO,
            BindingResult result,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "edit-employee";
        }

        restTemplate.put(BASE_URL + "/" + employeeDTO.getId(), employeeDTO);

        redirectAttributes.addFlashAttribute("success", "Employee updated successfully!");
        return "redirect:/employees";
    }

    @GetMapping("/employees/delete/{id}")
    public String deleteEmployee(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        restTemplate.delete(BASE_URL + "/" + id);

        redirectAttributes.addFlashAttribute("success", "Employee deleted successfully!");
        return "redirect:/employees";
    }
}
