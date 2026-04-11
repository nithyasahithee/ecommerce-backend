package com.example.Backend.model;

import javax.persistence.*;

@Entity
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    private String department;
    private Double hourlyRate;
    private Integer totalHours;
    private Integer remainingHours;
    private String requirements;
    private String location;
    private String status;
    private java.util.Date deadline;
    
    // Getters
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getDepartment() { return department; }
    public Double getHourlyRate() { return hourlyRate; }
    public Integer getTotalHours() { return totalHours; }
    public Integer getRemainingHours() { return remainingHours; }
    public String getRequirements() { return requirements; }
    public String getLocation() { return location; }
    public String getStatus() { return status; }
    public java.util.Date getDeadline() { return deadline; }
    
    // Setters
    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setDepartment(String department) { this.department = department; }
    public void setHourlyRate(Double hourlyRate) { this.hourlyRate = hourlyRate; }
    public void setTotalHours(Integer totalHours) { this.totalHours = totalHours; }
    public void setRemainingHours(Integer remainingHours) { this.remainingHours = remainingHours; }
    public void setRequirements(String requirements) { this.requirements = requirements; }
    public void setLocation(String location) { this.location = location; }
    public void setStatus(String status) { this.status = status; }
    public void setDeadline(java.util.Date deadline) { this.deadline = deadline; }
}