package com.example.firstjobapp.job;

import com.example.firstjobapp.exception.DataNotFoundException;
import com.example.firstjobapp.job.impl.JobServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/jobs")
public class JobController {

    private JobServiceImpl jobService;

    @PostMapping
    public ResponseEntity<Job> saveJob(@RequestBody Job job){
        return new ResponseEntity<>(jobService.saveJob(job), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<Job>> getAllJobs(){
        return ResponseEntity.ok(jobService.getJobs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Job> getJobById(@PathVariable Long id) throws DataNotFoundException {
        return ResponseEntity.ok(jobService.getJobById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Job> updateJobById(@PathVariable Long id, @RequestBody Job job) throws DataNotFoundException {
        return ResponseEntity.ok(jobService.updateJobById(id,job));
    }
}
