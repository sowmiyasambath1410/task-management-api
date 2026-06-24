package com.example.task_management_api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.task_management_api.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByTitleContainingIgnoreCase(String title);

}