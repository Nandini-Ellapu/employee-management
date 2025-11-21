package com.mycompany.employee_management.response;

public class ApiResponsePage<T> {

    private String status;
    private String message;
    private T data;          // e.g. List<EmployeeDTO>
    private int currentPage;
    private int totalPages;

    public ApiResponsePage() {
    }

    public ApiResponsePage(String status,
                           String message,
                           T data,
                           int currentPage,
                           int totalPages) {
        this.status = status;
        this.message = message;
        this.data = data;
        this.currentPage = currentPage;
        this.totalPages = totalPages;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }
    public void setData(T data) {
        this.data = data;
    }

    public int getCurrentPage() {
        return currentPage;
    }
    public void setCurrentPage(int currentPage) {
        this.currentPage = currentPage;
    }

    public int getTotalPages() {
        return totalPages;
    }
    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }
}
