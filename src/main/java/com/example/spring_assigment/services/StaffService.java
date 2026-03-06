package com.example.spring_assigment.services;

import com.example.spring_assigment.entities.Staff;
import com.example.spring_assigment.exceptions.EmployeeNotFound;
import com.example.spring_assigment.repository.StaffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StaffService {

    @Autowired
    StaffRepository staffRepository;

    public List<Staff> getAll(){
        return staffRepository.findAll();
    }

    public Staff getById(int id){
        return  staffRepository.findById(id).orElseThrow(new EmployeeNotFound());
    }

    public Staff insert(Staff staff){
       return staffRepository.save(staff);
    }

    public List<Staff> salaryGreater(){
        return staffRepository.findSalaryGreaterThan(2000);
    }

    public List<Staff> salaryExperienceBetween(){
        return staffRepository.findExperienceBetween(10,20);
    }

    public Staff maxSalary(){
        return  staffRepository.findMaxSalary();
    }

    public Staff updateSalary(int id,double salary){
        Staff staff = staffRepository.findById(id).orElse(null);
        assert staff != null;
        staff.setSalary(salary);
        return staffRepository.save(staff);
    }

    public Staff getMinExperience(){
        return staffRepository.findMinExperience();
    }

    public List<Staff> trainer(){
        return staffRepository.findByProfile("Trainer");
    }

    public List<Staff> notTrainer(){
        return staffRepository.findByProfileNot("Trainer");
    }

}
