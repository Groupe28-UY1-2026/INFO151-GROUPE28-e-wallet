package com.wallet.model;

import java.time.LocalDateTime;

public class User {
    private long id;
    private String fullname;
    private String email;
    private String passwordHash;
    private Role role;
    private LocalDateTime createdAt;
    private boolean status;
    
public User(long id, String fullName, String email, String passwordHash, 
    Role role, LocalDateTime createdAt, boolean status, String fullname) 
{
    this.id = id;
         this.fullname = fullname;
          this.email = email;
           this.passwordHash = passwordHash;
            this.role = role;
             this.createdAt = createdAt;
              this.status = status;
}   

public long getId() {
    return id;
}

public void setId(long id) {
    this.id = id;
}

public String getFullname() {
    return fullname;
}

public void setFullname(String fullname) {
    this.fullname = fullname;
}

public String getEmail() {
    return email;
}

public void setEmail(String email) {
    this.email = email;
}

public String getPassword() {
    return passwordHash;
}

public void setPassword(String password, String passwordHash) {
    this.passwordHash = passwordHash;
}

public Role getRole() {
    return role;
}

public void setRole(Role role) {
    this.role = role;
}

public LocalDateTime getCreatedAt() {
    return createdAt;
}

public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
}

public boolean getStatus() {
    return status;
}

public void setStatus(boolean status) {
    this.status = status;
}

public boolean isActive() {
        return status;
}
}
