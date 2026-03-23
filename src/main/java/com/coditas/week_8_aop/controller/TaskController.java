package com.coditas.week_8_aop.controller;

import com.coditas.week_8_aop.entity.Task;
import com.coditas.week_8_aop.service.TaskService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task){
        Task created = taskService.createTask(task);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks(){
        return ResponseEntity.ok(taskService.getAllTask());
    }

    @GetMapping("{id}")
    public ResponseEntity<Task> getById(@PathVariable Long id){
        return ResponseEntity.ok(taskService.getTaskById(id));
    }

    @PutMapping("{id}/status")
    public ResponseEntity<Task> updateTaskStatus(@PathVariable Long id, @RequestBody Map<String,String> body){
        String s = body.get("status");
        return ResponseEntity.ok(taskService.updateTaskStatus(id,s));
    }
    @PutMapping("{id}/priority")
    public ResponseEntity<Task> updateTaskPriority(@PathVariable Long id,@RequestBody Map<String,String> body){
        String s = body.get("priority");
        return ResponseEntity.ok(taskService.updateTaskStatus(id,s));
    }
    @GetMapping("/employee/{email}")
    public ResponseEntity<List<Task>> getTasksByEmployeeEmail(@PathVariable String email){
        return ResponseEntity.ok(taskService.getTasksByEmployeeEmail(email));

    }
    @GetMapping("/employee/{status}")
    public ResponseEntity<List<Task>> getTasksByStatus(@PathVariable String status){
        return ResponseEntity.ok(taskService.getTasksByStatus(status));
    }
    @GetMapping("/employee/{priority}")
    public ResponseEntity<List<Task>> getTasksByPriority(@PathVariable String priority){
        return ResponseEntity.ok(taskService.getTasksByPriority(priority));
    }
    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

}