package br.app.TasksAPI.controller;

import br.app.TasksAPI.model.TaskModel;
import br.app.TasksAPI.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task-api")
public class TaskController {

    public final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // POST
    @PostMapping
    public ResponseEntity<TaskModel> create(@RequestBody TaskModel taskModel) {
        TaskModel task = taskService.create(taskModel);
        return ResponseEntity.status(201).body(task);
    }

    // GET
    @GetMapping
    public ResponseEntity<List<TaskModel>> listarTask() {
        return ResponseEntity.ok(taskService.allTasks());
    }

    // Get - Id
    @GetMapping("/{id}")
    public ResponseEntity<TaskModel> listarTaskId(@PathVariable Long id) {
        TaskModel taskId = taskService.taskById(id);
        return ResponseEntity.ok(taskId);
    }

    //PUT
    @PutMapping("/{id}")
    public ResponseEntity<TaskModel> update(@PathVariable Long id, @RequestBody TaskModel taskModel) {
        taskModel.setId(id);
        TaskModel task = taskService.updateTask(taskModel);
        return ResponseEntity.ok(task);
    }

    //PATCH - status
    @PatchMapping("/{id}/status")
    public ResponseEntity<TaskModel> updateStatus(@PathVariable Long id, @RequestBody TaskModel taskModel) {
        taskModel.setId(id);
        TaskModel task = taskService.updateStatus(taskModel);
        return ResponseEntity.ok(task);
    }

    // DELETE - ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}
