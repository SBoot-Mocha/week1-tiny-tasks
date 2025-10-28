package com.crudActivity.TinyTasks.controller;

import com.crudActivity.TinyTasks.domain.Task;
import com.crudActivity.TinyTasks.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/api/todos")
//@CrossOrigin(origins = "http://localhost:5173")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public List<Task> getAllTask(){
        return taskService.taskList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTaskById(@PathVariable int id){
        Task task = taskService.getById(id);
        if (task == null) {
            return ResponseEntity.status(404).body(Map.of("error", "Not found"));
        }
        return ResponseEntity.ok(task);
    }

    @PostMapping
    public ResponseEntity<?> createTask(@RequestBody Map<String,String> body){
        String title = body.get("title");
        String description = body.get("description");
        try {
            Task newTask = taskService.create(title, description);
            return ResponseEntity.ok(newTask);
        } catch (IllegalAccessException e) {
            return ResponseEntity.badRequest().body(Map.of("error" , e.getMessage()));
        }
    }

    @PatchMapping("/{id}/toggle")
    public ResponseEntity<?> toggleTask(@PathVariable int id) {
        return taskService.getById(id).isDone() ?
                ResponseEntity.ok(taskService.updateStatus(id, false)) :
                ResponseEntity.ok(taskService.updateStatus(id, true));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id) {
        boolean removed = taskService.deleteTask(id);
        if (!removed)
            return ResponseEntity.status(404).body(Map.of("error", "Not found"));
        return ResponseEntity.noContent().build();
    }

}

