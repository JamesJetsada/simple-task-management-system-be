package com.taskmanagement.api.controller;
import org.springframework.web.bind.annotation.*;
import com.taskmanagement.api.models.TaskDTO;
import com.taskmanagement.api.service.TaskService;

import java.util.List;


@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {
    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    // 🔹 GET ALL
    @GetMapping
    public List<TaskDTO> getAll() {
        return service.getAll();
    }

    // 🔹 GET BY ID
    @GetMapping("/{id}")
    public TaskDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // 🔹 CREATE
    @PostMapping
    public TaskDTO create(@RequestBody TaskDTO task) {
        return service.create(task);
    }

    // 🔹 UPDATE
    @PutMapping("/{id}")
    public TaskDTO update(@PathVariable Long id, @RequestBody TaskDTO task) {
        return service.update(id, task);
    }

    // 🔹 DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        boolean deleted = service.delete(id);
        return deleted ? "Deleted" : "Not Found";
    }

}
