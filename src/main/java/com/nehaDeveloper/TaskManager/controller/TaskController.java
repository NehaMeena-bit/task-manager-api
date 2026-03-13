package com.nehaDeveloper.TaskManager.controller;

import com.nehaDeveloper.TaskManager.dto.TaskDTO;
import com.nehaDeveloper.TaskManager.entity.Task;
import com.nehaDeveloper.TaskManager.service.TaskService;
import com.nehaDeveloper.TaskManager.util.CsvExporter;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @PostMapping
    public Task createTask(@Valid @RequestBody TaskDTO dto) {
        return service.createTask(dto);
    }

    @GetMapping("/{id}")
    public Task getTask(@PathVariable Integer id) {
        return service.getTask(id);
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Integer id,
                           @RequestBody TaskDTO dto) {
        return service.updateTask(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Integer id) {
        service.deleteTask(id);
    }

    @GetMapping
    public List<Task> getAllTasks() {
        return service.getAllTasks();
    }

    @GetMapping("/search")
    public List<Task> searchTasks(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String tag,
            @RequestParam(required = false) LocalDate before,
            @RequestParam(required = false) LocalDate after
    ) {
        return service.searchTasks(keyword, tag, before, after);
    }

    @GetMapping("/summary")
    public Map<String,Object> summary() {
        return service.getSummary();
    }

    @GetMapping("/recommended")
    public List<Task> recommendedTasks() {
        return service.getRecommendedTasks();
    }

    @GetMapping("/paginated")
    public List<Task> paginated(
            @RequestParam int page,
            @RequestParam int size) {

        return service.getTasksPaginated(page,size);
    }

    @GetMapping("/export")
    public void exportTasks(HttpServletResponse response) throws Exception {

        response.setContentType("text/csv");
        response.setHeader("Content-Disposition",
                "attachment; filename=tasks.csv");

        List<Task> tasks = service.getAllTasks();

        PrintWriter writer = response.getWriter();

        CsvExporter.exportTasks(writer,tasks);
    }
}