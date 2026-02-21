package com.school.inventory.user;
import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


/**
 * User entity representing a user in the school inventory system.
 * 
 * This class is mapped to the "users" table in the database and contains
 * user profile information such as email, full name, role, and active status.
 * 
 * @author School Inventory System
 * @version 1.0
 */
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String email;
    private String full_name;
    private int role_id;
    private int is_active;
    private String google_id;
    private String picture_url;
    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getFull_name() {
        return full_name;
    }
    public void setFull_name(String full_name) {
        this.full_name = full_name;
    }
    public int getRole_id() {
        return role_id;
    }
    public void setRole_id(int role_id) {
        this.role_id = role_id;
    }
    public int getIs_active() {
        return is_active;
    }
    public void setIs_active(int is_active) {
        this.is_active = is_active;
    }
    
    public String getGoogle_id() {
        return google_id;
    }
    public void setGoogle_id(String google_id) {
        this.google_id = google_id;
    }
    public String getPictureUrl() {
        return picture_url;
    }
    public void setPictureUrl(String picture_url) {
        this.picture_url = picture_url;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }



    
    @Override
    public String toString() {
        return "User [id=" + id + ", email=" + email + ", full_name=" + full_name + ", role_id=" + role_id
                + ", is_active=" + is_active + ", created_at=" + createdAt + ", google_id=" + google_id + ", picture=" + picture_url + ", updated_at=" + updatedAt + "]";
    }

    
}
