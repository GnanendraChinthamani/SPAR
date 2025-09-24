package com.gnanu.spar.model;

public class LoginRequest {
    private String email;
    private String password;
    private int rotationNumber;
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public int getRotationNumber() { return rotationNumber; }
    public void setRotationNumber(int rotationNumber) { this.rotationNumber = rotationNumber; }
}