package com.vrs.model;


public class AuthRequest {
    private String employeeID;
    private String password;

    public AuthRequest() {}

    public AuthRequest(String employeeID, String password) {
        this.employeeID = employeeID;
        this.password = password;
    }


    public String getEmployeeID() {
        return employeeID;
    }

    public void setEmployeeID(String employeeID) {
        this.employeeID = employeeID;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
