package com.example.junit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.jpa.repository.Lock;

import com.example.mockito.repository.TaskRepository;

@SpringBootTest
class TaskServiceTest {
	@Mock

	private TaskRepository taskRepository;
 @InjectMocks
  private TaskService taskservice;
 
 @BeforeEach
 void setUp() {
	 MokitoAnnotation.openMocks(this);
	 
 }
 @Test
 void testAddTask(){
	 Task task = new Task(1,"LearrnMockito");
	 when(taskRepository.save(task).thenReturn(task));
	 Task result= taskService.addTask(task);
	 asserEquals("Learn Mockto",result getName());
	 verfify(taskRepository,time(1).save(task));
 }
 @Test
 void testAddTaskWithEmptyName() {
	        
 }
	


}
