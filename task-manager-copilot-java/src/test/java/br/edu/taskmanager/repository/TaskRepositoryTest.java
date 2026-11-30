package br.edu.taskmanager.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import br.edu.taskmanager.entity.Task;
import br.edu.taskmanager.entity.TaskPriority;
import br.edu.taskmanager.entity.TaskStatus;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

@DataJpaTest
class TaskRepositoryTest {
    @Autowired
    private TaskRepository repository;

    @Autowired
    private TestEntityManager entityManager;

    @BeforeEach
    void setUp() {
        entityManager.persist(new Task("Estudar Copilot", "Atividade", TaskStatus.PENDING, TaskPriority.HIGH));
        entityManager.persist(new Task("Copilot concluído", "Revisão", TaskStatus.DONE, TaskPriority.LOW));
        entityManager.persist(new Task("Planejar semana", "Organização", TaskStatus.PENDING, TaskPriority.MEDIUM));
        entityManager.flush();
    }

    @Test
    void shouldFindTitleWithoutMatchingCase() {
        List<Task> result = repository.findByFilters("cOpIlOt", null);

        assertEquals(List.of("Copilot concluído", "Estudar Copilot"), titles(result));
    }

    @Test
    void shouldFilterByStatusWithoutTitle() {
        List<Task> result = repository.findByFilters(null, TaskStatus.PENDING);

        assertEquals(List.of("Estudar Copilot", "Planejar semana"), titles(result));
    }

    @Test
    void shouldCombineTitleAndStatusFilters() {
        List<Task> result = repository.findByFilters("copilot", TaskStatus.PENDING);

        assertEquals(List.of("Estudar Copilot"), titles(result));
    }

    @Test
    void shouldReturnAllTasksWhenFiltersAreAbsent() {
        List<Task> result = repository.findByFilters(null, null);

        assertEquals(3, result.size());
    }

    private List<String> titles(List<Task> tasks) {
        return tasks.stream().map(Task::getTitle).sorted().toList();
    }
}
