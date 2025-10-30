package com.aditya.bustracking.Dto;


public class AuthResponse {
    private String token;
    private String username;
    private String email;
    private String role;
    private String name;

    // Constructors
    public AuthResponse(String token, String username, String email, String role, String name) {
        this.token = token;
        this.username = username;
        this.email = email;
        this.role = role;
        this.name = name;
    }

    // Getters and Setters
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}