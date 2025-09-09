package br.app.TasksAPI.service;

import br.app.TasksAPI.model.TaskModel;
import br.app.TasksAPI.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    public final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // POST
    public TaskModel create(TaskModel taskModel) {
        if (taskModel.getTitle() == null) {
            throw new RuntimeException("Title is required");
        }

        return taskRepository.save(taskModel);
    }

    // GET
    public List<TaskModel> allTasks() {
        return taskRepository.findAll();
    }

    // GET - Id
    public TaskModel taskById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Id não pode ser nulo.");
        }

        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task com ID"+id+" não encontrada"));
    }

    // PUT
    public TaskModel updateTask(TaskModel taskModel) {
        if (taskModel == null || taskModel.getId() == null) {
            throw new IllegalArgumentException("Task ou Id não pode ser nulo.");
        }

        TaskModel existingTask = taskRepository.findById(taskModel.getId())
                .orElseThrow(() -> new RuntimeException("Task não encontrada"));

        existingTask.setTitle(taskModel.getTitle());
        existingTask.setDescription(taskModel.getDescription());
        existingTask.setStatus(taskModel.getStatus());

        return taskRepository.save(existingTask);
    }

    // PATCH
    public TaskModel updateStatus(TaskModel taskModel) {
        if (taskModel == null || taskModel.getId() == null) {
            throw new IllegalArgumentException("Task e ID não pode ser nulo.");
        }

        TaskModel existingTask = taskRepository.findById(taskModel.getId())
                .orElseThrow(() -> new RuntimeException("Task não encontrada"));

        existingTask.setStatus(taskModel.getStatus());

        return taskRepository.save(existingTask);
    }

    // DELETE por id
    public void deleteTask(Long id) {
        if (!taskRepository.existsById(id)) {
            throw new RuntimeException("Task não encontrada");
        }

        taskRepository.deleteById(id);
    }
}
