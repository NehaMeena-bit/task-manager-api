package com.nehaDeveloper.TaskManager.service;

import com.nehaDeveloper.TaskManager.dto.TaskDTO;
import com.nehaDeveloper.TaskManager.entity.Task;
import com.nehaDeveloper.TaskManager.mapper.TaskMapper;
import com.nehaDeveloper.TaskManager.repository.TaskRepository;
import com.nehaDeveloper.TaskManager.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository repository;

    public TaskServiceImpl(TaskRepository repository) {
        this.repository = repository;
    }

    public Task createTask(TaskDTO dto) {
        Task task = TaskMapper.toEntity(dto);
        return repository.save(task);
    }

    public Task getTask(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
    }

    public Task updateTask(Integer id, TaskDTO dto) {

        Task task = getTask(id);

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());

        return repository.save(task);
    }

    public void deleteTask(Integer id) {
        repository.deleteById(id);
    }

    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    public List<Task> searchTasks(String keyword, String tag, LocalDate before, LocalDate after) {
        return repository.searchTasks(keyword, tag, before, after);
    }

    public Map<String,Object> getSummary() {

        List<Task> tasks = repository.findAll();

        int total = tasks.size();

        long completed = tasks.stream()
                .filter(t -> t.getStatus().name().equals("DONE"))
                .count();

        long pending = tasks.stream()
                .filter(t -> !t.getStatus().name().equals("DONE"))
                .count();

        long highPriority = tasks.stream()
                .filter(t -> t.getPriority().name().equals("HIGH"))
                .count();

        long overdue = tasks.stream()
                .filter(t -> t.getDueDate()!=null &&
                        t.getDueDate().isBefore(LocalDate.now()))
                .count();

        Task nextDue = tasks.stream()
                .filter(t -> t.getDueDate()!=null)
                .sorted(Comparator.comparing(Task::getDueDate))
                .findFirst()
                .orElse(null);

        Map<String,Object> summary = new HashMap<>();

        summary.put("totalTasks", total);
        summary.put("completedTasks", completed);
        summary.put("pendingTasks", pending);
        summary.put("highPriorityTasks", highPriority);
        summary.put("overdueTasks", overdue);
        summary.put("nextDueTask", nextDue);

        return summary;
    }

    public List<Task> getRecommendedTasks() {

        List<Task> tasks = repository.findAll();

        tasks.sort((a,b)->{

            int priorityCompare =
                    b.getPriority().ordinal() - a.getPriority().ordinal();

            if(priorityCompare!=0)
                return priorityCompare;

            int dateCompare =
                    a.getDueDate().compareTo(b.getDueDate());

            if(dateCompare!=0)
                return dateCompare;

            return b.getDescription().length()
                    - a.getDescription().length();
        });

        return tasks;
    }

    public List<Task> getTasksPaginated(int page,int size) {

        List<Task> tasks = repository.findAll();

        int start = (page-1)*size;
        int end = Math.min(start+size, tasks.size());

        if(start > tasks.size())
            return new ArrayList<>();

        return tasks.subList(start,end);
    }
}