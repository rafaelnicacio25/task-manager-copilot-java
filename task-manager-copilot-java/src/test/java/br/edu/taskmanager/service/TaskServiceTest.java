package br.edu.taskmanager.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import br.edu.taskmanager.dto.TaskRequest;
import br.edu.taskmanager.entity.Task;
import br.edu.taskmanager.entity.TaskPriority;
import br.edu.taskmanager.entity.TaskStatus;
import br.edu.taskmanager.exception.TaskNotFoundException;
import br.edu.taskmanager.repository.TaskRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class TaskServiceTest {
    @Mock
    TaskRepository repository;

    @InjectMocks
    TaskService service;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldCreateTaskWhenInputIsValid() {
        Task task = new Task("Estudar Copilot", "Laboratório", TaskStatus.PENDING, TaskPriority.MEDIUM);
        when(repository.save(any(Task.class))).thenReturn(task);

        var result = service.create(new TaskRequest(
                "Estudar Copilot", "Laboratório", TaskStatus.PENDING, TaskPriority.MEDIUM));

        assertEquals("Estudar Copilot", result.title());
        assertEquals(TaskPriority.MEDIUM, result.priority());
        verify(repository).save(any(Task.class));
    }

    @Test
    void shouldThrowWhenTaskDoesNotExist() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(TaskNotFoundException.class, () -> service.findById(99L));
    }

    @Test
    void shouldDeleteExistingTask() {
        Task task = new Task("Tarefa válida", "Descrição", TaskStatus.PENDING, TaskPriority.LOW);
        when(repository.findById(1L)).thenReturn(Optional.of(task));

        service.delete(1L);

        verify(repository).delete(task);
    }

    @Test
    void shouldUpdateExistingTask() {
        Task task = new Task("Título antigo", "Descrição", TaskStatus.PENDING, TaskPriority.LOW);
        when(repository.findById(1L)).thenReturn(Optional.of(task));

        var result = service.update(1L, new TaskRequest(
                "Título novo", "Nova descrição", TaskStatus.DONE, TaskPriority.HIGH));

        assertEquals(TaskStatus.DONE, result.status());
        assertEquals(TaskPriority.HIGH, result.priority());
        assertEquals("Título novo", result.title());
    }

    @Test
    void shouldTreatBlankTitleAsNoFilter() {
        when(repository.findByFilters(null, null)).thenReturn(List.of());

        assertTrue(service.findAll("  ", null).isEmpty());

        verify(repository).findByFilters(null, null);
    }
}
