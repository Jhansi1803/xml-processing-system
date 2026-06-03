package com.jhansi.xml_processor.repository;

import com.jhansi.xml_processor.entity.Job;
import com.jhansi.xml_processor.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ProcessingTaskRepository extends JpaRepository<Task, UUID> {

    List<Task> findByJob(Job job);

}