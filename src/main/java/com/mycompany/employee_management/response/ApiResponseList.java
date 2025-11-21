package com.mycompany.employee_management.response;

import com.mycompany.employee_management.dto.EmployeeDTO;
import java.util.List;

public class ApiResponseList {

    private String status;
    private String message;
    private List<EmployeeDTO> data;

    // getters and setters
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public List<EmployeeDTO> getData() { return data; }
    public void setData(List<EmployeeDTO> data) { this.data = data; }
}
