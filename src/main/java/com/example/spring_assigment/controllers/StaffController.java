package com.example.spring_assigment.controllers;

import com.example.spring_assigment.entities.Staff;
import com.example.spring_assigment.services.StaffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/staff")
public class StaffController {

    @Autowired
    StaffService staffService;


    @GetMapping
    public List<Staff> getAll(){
        return staffService.getAll();
    }

    @GetMapping("/{id}")
    public Staff getById(@PathVariable int id){
        return staffService.getById(id);
    }

    @PostMapping
    public Staff insert(@RequestBody Staff staff){
        return  staffService.insert(staff);
    }

    @GetMapping("/salary")
    public List<Staff> salaryGreater(){
        return staffService.salaryGreater();
    }

    @GetMapping("/experience")
    public List<Staff> expBetween(){
        return staffService.salaryExperienceBetween();
    }

    @GetMapping("/maxsalary")
    public Staff maxSalary(){
        return staffService.maxSalary();
    }

    @GetMapping("/minexperience")
    public Staff minExperience(){
        return staffService.getMinExperience();
    }

    @PutMapping("/update/{id}/{salary}")
    public Staff updateSalary(@PathVariable int id,
                              @PathVariable double salary){
        return staffService.updateSalary(id,salary);
    }

    @GetMapping("/trainer")
    public List<Staff> trainer(){
        return staffService.trainer();
    }

    @GetMapping("/nottrainer")
    public List<Staff> notTrainer(){
        return staffService.notTrainer();
    }

}
