package com.coditas.week_8_aop.entity;


import com.coditas.week_8_aop.enums.Priority;
import com.coditas.week_8_aop.enums.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String employeeName;

    private String employeeEmail;

    private String taskTitle;

    private String taskDescription;

    @Enumerated(EnumType.STRING)
    private Priority priority;

    @Enumerated(EnumType.STRING)
    private Status status;

    private LocalDateTime createdDate;

    private LocalDateTime updatedDate;

    @PrePersist
    protected void onCreate(){
        this.createdDate = LocalDateTime.now();
        this.updatedDate=LocalDateTime.now();
        if(this.status==null){
            this.status=Status.ASSIGNED;
        }
    }
    @PreUpdate
    protected void onUpdate(){
        this.updatedDate = LocalDateTime.now();
    }

}
