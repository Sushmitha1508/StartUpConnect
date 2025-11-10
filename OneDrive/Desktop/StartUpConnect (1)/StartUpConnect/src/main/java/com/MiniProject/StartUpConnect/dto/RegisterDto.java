package com.MiniProject.StartUpConnect.dto;
import lombok.Data;


@Data                     // <-- generates getters, setters, toString, etc.
public class RegisterDto {
    private String email;
    private String password;
    private String role;   // "STARTUP" or "INVESTOR"

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
