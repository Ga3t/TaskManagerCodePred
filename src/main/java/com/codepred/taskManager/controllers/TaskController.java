package com.codepred.taskManager.controllers;


import com.codepred.taskManager.dto.TaskPageResponse;
import com.codepred.taskManager.dto.TaskRequest;
import com.codepred.taskManager.dto.TaskResponse;
import com.codepred.taskManager.services.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }


    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody TaskRequest request){
        TaskResponse response = taskService.createTask(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<TaskPageResponse>getListOfTasks(@RequestParam(value = "pageSize", defaultValue ="10") int size,
                                                          @RequestParam(value = "pageNo", defaultValue = "0") int page){
        TaskPageResponse response = taskService.getAllTasks(size,page);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTask(@PathVariable Long id){
        TaskResponse response = taskService.getTaskById(id);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(@PathVariable Long id,
                                                   @Valid @RequestBody TaskRequest request){
        TaskResponse response = taskService.updateTask(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id){

        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}
