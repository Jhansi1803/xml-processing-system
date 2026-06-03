package com.jhansi.xml_processor.service;

import com.jhansi.xml_processor.entity.Record;
import com.jhansi.xml_processor.entity.Task;
import com.jhansi.xml_processor.repository.ProcessingTaskRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class XmlProcessingService {

    private final XmlDownloadService xmlDownloadService;
    private final XmlParserService xmlParserService;
    private final RecordService recordService;
    private final ProcessingTaskRepository taskRepository;

    public XmlProcessingService(
            XmlDownloadService xmlDownloadService,
            XmlParserService xmlParserService,
            RecordService recordService,
            ProcessingTaskRepository taskRepository) {

        this.xmlDownloadService = xmlDownloadService;
        this.xmlParserService = xmlParserService;
        this.recordService = recordService;
        this.taskRepository = taskRepository;
    }

    @Async
    public void processXml(UUID taskId, String url) {

        Task task = taskRepository.findById(taskId)
                .orElseThrow();

        task.setStatus("IN_PROGRESS");
        taskRepository.save(task);

        try {

            String xmlContent =
                    xmlDownloadService.downloadXml(url);

            List<Record> records =
                    xmlParserService.parse(
                            xmlContent,
                            url
                    );

            for (Record record : records) {
                record.setTask(task);
            }

            recordService.saveRecords(records);

            task.setStatus("COMPLETED");
            task.setCompletedAt(LocalDateTime.now());

            taskRepository.save(task);

            System.out.println(
                    "Completed URL : "
                            + url
                            + " Records Saved : "
                            + records.size()
            );

        } catch (Exception e) {

            task.setStatus("FAILED");
            task.setErrorMessage(e.getMessage());
            task.setCompletedAt(LocalDateTime.now());

            taskRepository.save(task);

            System.out.println(
                    "Failed URL : "
                            + url
            );

            e.printStackTrace();
        }
    }
}