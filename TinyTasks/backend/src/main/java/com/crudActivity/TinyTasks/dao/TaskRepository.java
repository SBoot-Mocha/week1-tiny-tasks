package com.crudActivity.TinyTasks.dao;

import com.crudActivity.TinyTasks.domain.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class TaskRepository {

    private final List<Task> tasks = new ArrayList<>();
    private int currentId = 1;

    public TaskRepository(){
        tasks.add(new Task(currentId++,"First Task","Primera task",false));
    }


    public List<Task> getAllTasks() {
        return tasks;
    }

    public Task getTaskById(int id) {
        return tasks.stream()
                .filter(task -> task.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Task save(Task task) {
        task.setId(currentId++);
        tasks.add(task);
        return task;
    }

    public boolean delete(int id) {
        return tasks.removeIf(task -> task.getId() == id);
    }

}
