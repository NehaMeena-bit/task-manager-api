package com.nehaDeveloper.TaskManager.repository;

import com.nehaDeveloper.TaskManager.enums.Priority;
import com.nehaDeveloper.TaskManager.enums.Status;
import com.nehaDeveloper.TaskManager.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Integer> {
    List<Task> findByStatusAndPriority(Status status, Priority priority);

    @Query("""
SELECT t FROM Task t
WHERE (:keyword IS NULL OR 
      lower(t.title) LIKE lower(concat('%',:keyword,'%')) OR 
      lower(t.description) LIKE lower(concat('%',:keyword,'%')))
AND (:tag IS NULL OR lower(t.tags) LIKE lower(concat('%',:tag,'%')))
AND (:before IS NULL OR t.dueDate <= :before)
AND (:after IS NULL OR t.dueDate >= :after)
""")
    List<Task> searchTasks(
            @Param("keyword") String keyword,
            @Param("tag") String tag,
            @Param("before") LocalDate before,
            @Param("after") LocalDate after
    );
}
