package org.example.gateway.dto;

import java.util.Set;

public class UserDTO {
    private Long id;
    private String username;
    private String password; // используется только при регистрации
    private Set<String> roles;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Set<String> getRoles() { return roles; }
    public void setRoles(Set<String> roles) { this.roles = roles; }
}
