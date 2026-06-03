package com.jhansi.xml_processor.repository;

import com.jhansi.xml_processor.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProcessingJobRepository extends JpaRepository<Job, UUID> {

}