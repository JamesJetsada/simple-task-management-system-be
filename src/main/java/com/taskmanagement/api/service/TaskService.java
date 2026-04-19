package com.taskmanagement.api.service;



import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import com.taskmanagement.api.models.TaskDTO;

@Service
public class TaskService {
    private final List<TaskDTO> tasks = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    // GET ALL
    public List<TaskDTO> getAll() {
        return tasks;
    }

    // GET BY ID
    public TaskDTO getById(Long id) {
        return tasks.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // CREATE
    public TaskDTO create(TaskDTO task) {
        task.setId(idGenerator.getAndIncrement());
        tasks.add(task);
        return task;
    }

    // UPDATE
    public TaskDTO update(Long id, TaskDTO updated) {
        for (TaskDTO t : tasks) {
            if (t.getId().equals(id)) {
                t.setTitle(updated.getTitle());
                t.setDescription(updated.getDescription());
                t.setPriority(updated.getPriority());
                t.setDueDate(updated.getDueDate());
                t.setStatus(updated.getStatus());
                return t;
            }
        }
        return null;
    }

    // DELETE
    public boolean delete(Long id) {
        return tasks.removeIf(t -> t.getId().equals(id));
    }
}
