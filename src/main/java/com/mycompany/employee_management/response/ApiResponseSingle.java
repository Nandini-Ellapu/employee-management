package com.mycompany.employee_management.response;

import com.mycompany.employee_management.dto.EmployeeDTO;

public class ApiResponseSingle {

    private String status;
    private String message;
    private EmployeeDTO data;

    // getters and setters
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public EmployeeDTO getData() { return data; }
    public void setData(EmployeeDTO data) { this.data = data; }
}
