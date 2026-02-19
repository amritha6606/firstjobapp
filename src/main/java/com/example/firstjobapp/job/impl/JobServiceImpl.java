package com.example.firstjobapp.job.impl;

import com.example.firstjobapp.exception.DataNotFoundException;
import com.example.firstjobapp.job.Job;
import com.example.firstjobapp.job.JobRepository;
import com.example.firstjobapp.job.JobService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class JobServiceImpl implements JobService {

    private JobRepository jobRepository;

    public Job saveJob(Job job){
        return jobRepository.save(job);
    }

    public List<Job> getJobs(){
        return jobRepository.findAll();
    }

    public Job getJobById(Long id) throws DataNotFoundException {
         return jobRepository.findById(id)
                 .orElseThrow(()-> new DataNotFoundException("Job id not exists"+id));
    }

    @Override
    public Job updateJobById(Long id, Job job) throws DataNotFoundException {
         Optional<Job> optionalJob = jobRepository.findById(id);
         if(optionalJob.isPresent()){
             Job jobToBeUpdated = optionalJob.get();
             jobToBeUpdated.setDescription(job.getDescription());
             jobToBeUpdated.setTitle(job.getTitle());
             jobToBeUpdated.setMinSalary(job.getMinSalary());
             jobToBeUpdated.setMaxSalary(job.getMaxSalary());
             jobToBeUpdated.setLocation(job.getLocation());
             return jobRepository.save(jobToBeUpdated);
         }
         else{
             throw new DataNotFoundException("Job id not exists "+id);
         }

    }
}
