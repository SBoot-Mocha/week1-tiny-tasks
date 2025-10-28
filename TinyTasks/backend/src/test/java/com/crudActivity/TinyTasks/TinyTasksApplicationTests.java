package com.crudActivity.TinyTasks;

import com.crudActivity.TinyTasks.dao.TaskRepository;
import com.crudActivity.TinyTasks.service.TaskService;
import org.junit.jupiter.api.*;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TinyTasksApplicationTests {

    private TaskService service;

    @BeforeEach
    void setup() {
        service = new TaskService(new TaskRepository());
    }

    @Test
    void createValidTodo() throws IllegalAccessException {
        var task = service.create("Learn JUnit", "Write unit tests for TinyTasks application");
        assertEquals("Learn JUnit", task.getTitle());
        assertFalse(task.isDone());
    }

    @Test
    void createInvalidTodoThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.create("title","no description"));
    }

    @Test
    void toggleExistingTodo() throws IllegalAccessException {
        var task = service.create("Test toggle","Toggle this task status");
        var toggled = service.toggle(task.getId()).get();
        assertTrue(toggled.isDone());
    }

    @Test
    void toggleNonExistingTodoReturnsEmpty() {
        assertTrue(service.toggle(99).isEmpty());
    }

    @Test
    void deleteExistingTodo() throws IllegalAccessException {
        var task = service.create("Delete me","Please delete this task");
        assertTrue(service.deleteTask(task.getId()));
    }

    @Test
    void deleteNonExistingTodo() {
        assertFalse(service.deleteTask(100));
    }

}
