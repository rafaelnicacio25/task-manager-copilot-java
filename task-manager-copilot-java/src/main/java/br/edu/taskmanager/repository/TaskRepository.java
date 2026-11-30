package br.edu.taskmanager.repository;
import br.edu.taskmanager.entity.Task;
import br.edu.taskmanager.entity.TaskStatus;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TaskRepository extends JpaRepository<Task,Long> {
    @Query("""
        SELECT task FROM Task task
        WHERE (:title IS NULL OR LOWER(task.title) LIKE LOWER(CONCAT('%', :title, '%')))
        AND (:status IS NULL OR task.status = :status)
        """)
    List<Task> findByFilters(@Param("title") String title, @Param("status") TaskStatus status);
}
