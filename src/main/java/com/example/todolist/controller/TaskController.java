// src/main/java/com/example/todolist/controller/TaskController.java
package com.example.todolist.controller;

import com.example.todolist.model.Task;
import com.example.todolist.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

// @RestController marks this class as a REST controller.
// @RequestMapping("/api/tasks") sets the base URL for all endpoints in this controller.
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    // @Autowired tells Spring to inject the TaskRepository bean here.
    private final TaskRepository taskRepository;

    @Autowired
    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // CREATE: POST request to create a new task.
    // @PostMapping maps an HTTP POST request to this method.
    // @RequestBody indicates that the request body will be mapped to the Task object.
    @PostMapping
    public Task createTask(@RequestBody Task task) {
        // save() method is provided by JpaRepository.
        return taskRepository.save(task);
    }

    // READ: GET request to retrieve all tasks.
    // @GetMapping maps an HTTP GET request to this method.
    @GetMapping
    public List<Task> getAllTasks() {
        // findAll() method is provided by JpaRepository.
        return taskRepository.findAll();
    }

    // READ: GET request to retrieve a single task by ID.
    // @GetMapping("/{id}") maps a GET request with a path variable.
    // @PathVariable extracts the ID from the URL.
    @GetMapping("/{id}")
    public Optional<Task> getTaskById(@PathVariable Long id) {
        // findById() method is provided by JpaRepository.
        return taskRepository.findById(id);
    }

    // UPDATE: PUT request to update an existing task.
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task taskDetails) {
        // First, check if the task exists.
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id " + id));

        // Update the task's properties.
        task.setTitle(taskDetails.getTitle());
        task.setCompleted(taskDetails.isCompleted());

        // Save the updated task.
        return taskRepository.save(task);
    }

    // DELETE: DELETE request to delete a task by ID.
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        // deleteById() method is provided by JpaRepository.
        taskRepository.deleteById(id);
    }
}
