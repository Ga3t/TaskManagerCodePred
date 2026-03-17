package com.codepred.taskManager.services;

import com.codepred.taskManager.dto.TaskPageResponse;
import com.codepred.taskManager.dto.TaskRequest;
import com.codepred.taskManager.dto.TaskResponse;
import com.codepred.taskManager.exceptions.TaskNotFoundException;
import com.codepred.taskManager.mapper.TaskMapper;
import com.codepred.taskManager.models.Status;
import com.codepred.taskManager.models.TaskEntity;
import com.codepred.taskManager.repositories.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceImplTest {

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private TaskMapper taskMapper;

    @InjectMocks
    private TaskServiceImpl taskService;

    @Test
    void createTask_shouldSaveEntityAndReturnMappedResponse() {
        TaskRequest request = new TaskRequest("Title", "Desc", Status.NEW);

        TaskEntity saved = new TaskEntity();
        saved.setId(1L);
        saved.setTitle("Title");
        saved.setDescription("Desc");
        saved.setStatus(Status.NEW);
        saved.setCreatedAt(LocalDateTime.now());

        TaskResponse expected = new TaskResponse(
                1L, "Title", "Desc", Status.NEW, saved.getCreatedAt()
        );

        when(taskRepository.save(any(TaskEntity.class))).thenReturn(saved);
        when(taskMapper.taskEntityToResponse(saved)).thenReturn(expected);

        TaskResponse result = taskService.createTask(request);

        assertNotNull(result);
        assertEquals(1L, result.id());
        assertEquals("Title", result.title());
        assertEquals("Desc", result.description());
        assertEquals(Status.NEW, result.taskStatus());

        ArgumentCaptor<TaskEntity> captor = ArgumentCaptor.forClass(TaskEntity.class);
        verify(taskRepository).save(captor.capture());
        TaskEntity toSave = captor.getValue();
        assertEquals("Title", toSave.getTitle());
        assertEquals("Desc", toSave.getDescription());
        assertEquals(Status.NEW, toSave.getStatus());
        assertNotNull(toSave.getCreatedAt());

        verify(taskMapper).taskEntityToResponse(saved);
    }

    @Test
    void getAllTasks_shouldReturnMappedPageResponse() {
        TaskEntity e1 = new TaskEntity();
        e1.setId(1L);
        TaskEntity e2 = new TaskEntity();
        e2.setId(2L);

        Page<TaskEntity> page = new PageImpl<>(List.of(e1, e2));

        TaskPageResponse expected = new TaskPageResponse(
                List.of(
                        new TaskResponse(1L, "t1", null, Status.NEW, LocalDateTime.now()),
                        new TaskResponse(2L, "t2", null, Status.NEW, LocalDateTime.now())
                ),
                10,
                0,
                true,
                2
        );

        when(taskRepository.findAll(any(Pageable.class))).thenReturn(page);
        when(taskMapper.taskEntityPageToPageResponse(page)).thenReturn(expected);

        TaskPageResponse result = taskService.getAllTasks(10, 0);

        assertNotNull(result);
        assertEquals(expected, result);
        verify(taskRepository).findAll(any(Pageable.class));
        verify(taskMapper).taskEntityPageToPageResponse(page);
    }

    @Test
    void getTaskById_shouldReturnMappedResponse_whenExists() {
        TaskEntity entity = new TaskEntity();
        entity.setId(1L);
        entity.setTitle("Task");
        entity.setStatus(Status.IN_PROGRESS);
        entity.setCreatedAt(LocalDateTime.now());

        TaskResponse expected = new TaskResponse(
                1L, "Task", null, Status.IN_PROGRESS, entity.getCreatedAt()
        );

        when(taskRepository.findById(1L)).thenReturn(Optional.of(entity));
        when(taskMapper.taskEntityToResponse(entity)).thenReturn(expected);

        TaskResponse result = taskService.getTaskById(1L);

        assertEquals(expected, result);
        verify(taskRepository).findById(1L);
        verify(taskMapper).taskEntityToResponse(entity);
    }

    @Test
    void getTaskById_shouldThrow_whenNotExists() {
        when(taskRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(TaskNotFoundException.class, () -> taskService.getTaskById(99L));
        verify(taskRepository).findById(99L);
        verifyNoInteractions(taskMapper);
    }

    @Test
    void updateTask_shouldUpdateAndReturnMappedResponse() {
        TaskEntity existing = new TaskEntity();
        existing.setId(1L);
        existing.setTitle("Old");
        existing.setDescription("Old desc");
        existing.setStatus(Status.NEW);
        existing.setCreatedAt(LocalDateTime.now());

        TaskRequest request = new TaskRequest("New", "New desc", Status.DONE);

        TaskEntity saved = new TaskEntity();
        saved.setId(1L);
        saved.setTitle("New");
        saved.setDescription("New desc");
        saved.setStatus(Status.DONE);
        saved.setCreatedAt(existing.getCreatedAt());

        TaskResponse expected = new TaskResponse(
                1L, "New", "New desc", Status.DONE, existing.getCreatedAt()
        );

        when(taskRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(taskRepository.save(any(TaskEntity.class))).thenReturn(saved);
        when(taskMapper.taskEntityToResponse(saved)).thenReturn(expected);

        TaskResponse result = taskService.updateTask(1L, request);

        assertEquals(expected, result);

        ArgumentCaptor<TaskEntity> captor = ArgumentCaptor.forClass(TaskEntity.class);
        verify(taskRepository).save(captor.capture());
        TaskEntity toSave = captor.getValue();
        assertEquals("New", toSave.getTitle());
        assertEquals("New desc", toSave.getDescription());
        assertEquals(Status.DONE, toSave.getStatus());
        assertEquals(existing.getCreatedAt(), toSave.getCreatedAt());

        verify(taskMapper).taskEntityToResponse(saved);
    }

    @Test
    void updateTask_shouldThrow_whenNotExists() {
        when(taskRepository.findById(99L)).thenReturn(Optional.empty());
        TaskRequest request = new TaskRequest("T", null, Status.NEW);

        assertThrows(TaskNotFoundException.class, () -> taskService.updateTask(99L, request));
        verify(taskRepository).findById(99L);
        verify(taskRepository, never()).save(any(TaskEntity.class));
        verifyNoInteractions(taskMapper);
    }

    @Test
    void deleteTask_shouldDelete_whenExists() {
        when(taskRepository.existsById(1L)).thenReturn(true);

        assertDoesNotThrow(() -> taskService.deleteTask(1L));

        verify(taskRepository).existsById(1L);
        verify(taskRepository).deleteById(1L);
    }

    @Test
    void deleteTask_shouldThrow_whenNotExists() {
        when(taskRepository.existsById(99L)).thenReturn(false);

        assertThrows(TaskNotFoundException.class, () -> taskService.deleteTask(99L));

        verify(taskRepository).existsById(99L);
        verify(taskRepository, never()).deleteById(anyLong());
        verifyNoInteractions(taskMapper);
    }
}