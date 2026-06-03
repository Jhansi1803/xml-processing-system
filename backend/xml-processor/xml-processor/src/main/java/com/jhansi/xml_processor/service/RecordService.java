package com.jhansi.xml_processor.service;

import com.jhansi.xml_processor.entity.Record;
import com.jhansi.xml_processor.entity.Task;
import com.jhansi.xml_processor.repository.RecordRepository;
import com.jhansi.xml_processor.repository.ProcessingTaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RecordService {

    private final RecordRepository recordRepository;
    private final ProcessingTaskRepository taskRepository;

    public RecordService(
            RecordRepository recordRepository,
            ProcessingTaskRepository taskRepository) {

        this.recordRepository = recordRepository;
        this.taskRepository = taskRepository;
    }

    public List<Record> saveRecords(List<Record> records) {

        return recordRepository.saveAll(records);
    }

    public List<Record> getRecordsByTask(UUID taskId) {

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        return recordRepository.findByTask(task);
    }
}