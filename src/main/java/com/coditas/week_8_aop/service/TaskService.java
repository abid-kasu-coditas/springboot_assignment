package com.coditas.week_8_aop.service;

import com.coditas.week_8_aop.entity.Task;
import com.coditas.week_8_aop.enums.Priority;
import com.coditas.week_8_aop.enums.Status;
import com.coditas.week_8_aop.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    public final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository){
        this.taskRepository = taskRepository;
    }

    public Task createTask(Task task){
        return taskRepository.save(task);
    }
    public List<Task> getAllTask(){
        return taskRepository.findAll();
    }

    public Task getTaskById(Long id){
        return taskRepository.findById(id).orElseThrow(()-> new RuntimeException("ddd"));
    }
    public Task updateTaskStatus(Long id,String status){
        Task task = getTaskById(id);
        Status newStatus = Status.valueOf(status.toUpperCase());
        task.setStatus(newStatus);
        Task updated = taskRepository.save(task);
        return updated;
    }
    public Task updateTaskPriority(Long id,String priority){
        Task task = getTaskById(id);
        Priority newPriority = Priority.valueOf(priority.toUpperCase());
        task.setPriority(newPriority);
        Task updated = taskRepository.save(task);
        return updated;
    }
    public List<Task> getTasksByEmployeeEmail(String email){
        return taskRepository.findByEmployeeEmail(email);
    }

    public List<Task> getTasksByStatus(String status){
        Status s = Status.valueOf(status.toUpperCase());
        return taskRepository.findByStatus(s);
    }

    public List<Task> getTasksByPriority(String priority){
        Priority p = Priority.valueOf(priority.toUpperCase());
        return taskRepository.findByPriority(p);
    }
    public void deleteTask(Long id){
        taskRepository.deleteById(id);

    }

}
