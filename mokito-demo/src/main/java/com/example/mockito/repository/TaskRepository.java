package com.example.mockito.repository;

import java.util.List;
import com.example.mockito.model.*;  
public interface TaskRepository {
	List<Task> findAll();
	Task save(Task task);
	

}
