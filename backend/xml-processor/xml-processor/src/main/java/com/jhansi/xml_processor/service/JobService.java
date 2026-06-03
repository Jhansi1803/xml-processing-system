package com.jhansi.xml_processor.service;

import com.jhansi.xml_processor.entity.Job;
import com.jhansi.xml_processor.entity.Task;
import com.jhansi.xml_processor.repository.ProcessingJobRepository;
import com.jhansi.xml_processor.repository.ProcessingTaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class JobService {

    private final ProcessingJobRepository jobRepository;
    private final ProcessingTaskRepository taskRepository;
    private final XmlProcessingService xmlProcessingService;

    public JobService(
            ProcessingJobRepository jobRepository,
            ProcessingTaskRepository taskRepository,
            XmlProcessingService xmlProcessingService) {

        this.jobRepository = jobRepository;
        this.taskRepository = taskRepository;
        this.xmlProcessingService = xmlProcessingService;
    }

    public Job createJob(List<String> urls) {

        Job job = new Job();

        job.setStatus("PENDING");
        job.setTotalUrls(urls.size());
        job.setCompleted(0);
        job.setFailed(0);
        job.setPending(urls.size());
        job.setStartedAt(LocalDateTime.now());

        Job savedJob = jobRepository.save(job);

        for (String url : urls) {

            Task task = new Task();

            task.setJob(savedJob);
            task.setUrl(url);
            task.setStatus("PENDING");
            task.setStartedAt(LocalDateTime.now());

            Task savedTask = taskRepository.save(task);

            xmlProcessingService.processXml(
                    savedTask.getId(),
                    url
            );
        }

        return savedJob;
    }

    public List<Job> getAllJobs() {

        return jobRepository.findAll();
    }

    public Job getJobById(UUID id) {

        return jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));
    }

    public List<Task> getTasksByJob(UUID jobId) {

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        return taskRepository.findByJob(job);
    }
}