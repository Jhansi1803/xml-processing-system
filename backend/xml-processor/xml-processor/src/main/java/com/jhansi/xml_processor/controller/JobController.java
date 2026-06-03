package com.jhansi.xml_processor.controller;

import com.jhansi.xml_processor.dto.JobRequest;
import com.jhansi.xml_processor.entity.Job;
import com.jhansi.xml_processor.entity.Record;
import com.jhansi.xml_processor.entity.Task;
import com.jhansi.xml_processor.service.JobService;
import com.jhansi.xml_processor.service.RecordService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/jobs")
public class JobController {

    private final JobService jobService;
    private final RecordService recordService;

    public JobController(
            JobService jobService,
            RecordService recordService) {

        this.jobService = jobService;
        this.recordService = recordService;
    }

    @PostMapping
    public Job createJob(@RequestBody JobRequest request) {

        return jobService.createJob(
                request.getUrls()
        );
    }

    @GetMapping
    public List<Job> getAllJobs() {

        return jobService.getAllJobs();
    }

    @GetMapping("/{id}")
    public Job getJob(@PathVariable UUID id) {

        return jobService.getJobById(id);
    }

    @GetMapping("/{id}/tasks")
    public List<Task> getTasks(
            @PathVariable UUID id) {

        return jobService.getTasksByJob(id);
    }

    @GetMapping("/{jobId}/tasks/{taskId}/records")
    public List<Record> getRecords(
            @PathVariable UUID jobId,
            @PathVariable UUID taskId) {

        return recordService.getRecordsByTask(taskId);
    }

    @GetMapping("/health")
    public String health() {

        return "Application Running";
    }
}