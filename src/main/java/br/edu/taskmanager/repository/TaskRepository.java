package br.edu.taskmanager.repository;
import br.edu.taskmanager.entity.Task;
import br.edu.taskmanager.entity.TaskStatus;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TaskRepository extends JpaRepository<Task,Long> {
    @Query("""
        select t from Task t
        where (:title is null or lower(t.title) like lower(concat('%', :title, '%')))
        and (:status is null or t.status = :status)
        """)
    List<Task> findFiltered(@Param("title") String title, @Param("status") TaskStatus status);
}
