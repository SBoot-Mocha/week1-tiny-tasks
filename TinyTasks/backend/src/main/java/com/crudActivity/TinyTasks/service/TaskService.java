package com.crudActivity.TinyTasks.service;

import com.crudActivity.TinyTasks.dao.TaskRepository;
import com.crudActivity.TinyTasks.domain.Task;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> taskList (){
        return taskRepository.getAllTasks();
    }

    public Task create(String title, String description) throws IllegalAccessException {
      if (title == null || title.isEmpty() || description == null || description.isEmpty()) {
          throw new IllegalAccessException("Title or Description is required");
      };
      return taskRepository.save(new Task(0, title, description, false));
    };

    public Task getById (int id){
        return taskRepository.getTaskById(id);
    }

    public Task updateStatus (int id, boolean status){
        Task task = taskRepository.getTaskById(id);
        if (task != null){
            task.setDone(status);
        }
        return task;
    }

    public boolean deleteTask (int id){
        return taskRepository.delete(id);
    }

    public Optional<Task> toggle(int id) {
        Optional<Task> taskOpt = Optional.ofNullable(taskRepository.getTaskById(id));
        taskOpt.ifPresent(task -> task.setDone(!task.isDone()));
        return taskOpt;
    }

}
