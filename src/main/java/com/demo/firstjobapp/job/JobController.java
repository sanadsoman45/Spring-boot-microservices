package com.demo.firstjobapp.job;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/jobs")
public class JobController {

    private List<Job> jobs = new ArrayList<>();

    // GET all jobs
    @GetMapping
    public List<Job> findAll() {
        if (jobs.isEmpty()) {
            jobs.add(new Job(
                    1L,
                    "Jr. Angular Developer",
                    "This is an entry level job",
                    "4,50,000",
                    "9,60,000",
                    "Mumbai"
            ));
        }
        return jobs;
    }

    // GET job by ID
    @GetMapping("/{id}")
    public ResponseEntity<Job> getJobById(@PathVariable Long id) {
        return jobs.stream()
                .filter(job -> job.getId() == id)
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // CREATE job
    @PostMapping
    public ResponseEntity<Map<String, String>> saveJob(@RequestBody Job job) {
        jobs.add(job);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("msg", "success"));
    }

    // DELETE job
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteJob(@PathVariable Long id) {
        boolean removed = jobs.removeIf(job -> job.getId() ==id);

        if (removed) {
            return ResponseEntity.ok(Map.of("msg", "deleted successfully"));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("msg", "job not found"));
    }

    // UPDATE job
    @PutMapping("/{id}")
    public ResponseEntity<Job> updateJob(@PathVariable Long id, @RequestBody Job updateJob) {
        for (Job job : jobs) {
            if (job.getId() == id) {
                job.setTitle(updateJob.getTitle());
                job.setDescription(updateJob.getDescription());
                job.setLocation(updateJob.getLocation());
                job.setMinSalary(updateJob.getMinSalary());
                job.setMaxSalary(updateJob.getMaxSalary());
                return ResponseEntity.ok(job);
            }
        }
        return ResponseEntity.notFound().build();
    }
}
