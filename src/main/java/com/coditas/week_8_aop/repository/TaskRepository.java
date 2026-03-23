package com.coditas.week_8_aop.repository;

import com.coditas.week_8_aop.entity.Task;
import com.coditas.week_8_aop.enums.Priority;
import com.coditas.week_8_aop.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {


    List<Task> findByEmployeeEmail(String employeeEmail);

    List<Task> findByStatus(Status s);

    List<Task> findByPriority(Priority p);
}
