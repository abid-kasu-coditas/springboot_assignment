package com.example.spring_assigment.entities;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "staff")
public class Staff {
    @Id
    private int staffid;
    @NotBlank
    private String name;
    private String profile;
    @Positive
    private double salary;
    private int experience;

    public String getProfile() {
        return profile;
    }

    @PreDestroy
    public void preDestroy(){
        System.out.println("Pre Construct called");
    }

    @PostConstruct
    public void postConstruct(){
        System.out.println("Post Construct called.");
    }
    public void setProfile(String profile) {
        this.profile = profile;
    }

    public int getStaffid() {
        return staffid;
    }

    public void setStaffid(int staffid) {
        this.staffid = staffid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }
}
