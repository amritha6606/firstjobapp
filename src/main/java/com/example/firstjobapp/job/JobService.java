package com.example.firstjobapp.job;

import com.example.firstjobapp.exception.DataNotFoundException;

import java.util.List;

public interface JobService {

    public Job saveJob(Job job);
    public List<Job> getJobs();
    public Job getJobById(Long id) throws DataNotFoundException;
    public Job updateJobById(Long id, Job job) throws DataNotFoundException;
}
