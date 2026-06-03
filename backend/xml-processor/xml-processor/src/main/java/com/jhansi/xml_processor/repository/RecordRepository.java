package com.jhansi.xml_processor.repository;

import com.jhansi.xml_processor.entity.Record;
import com.jhansi.xml_processor.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface RecordRepository extends JpaRepository<Record, UUID> {

    List<Record> findByTask(Task task);

}