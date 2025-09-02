package com.example.firstjobapp.job;

import com.example.firstjobapp.ApiResponse;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/job")
public class JobController {

    private final IJobService jobService;

    public JobController(@Qualifier("jobService") IJobService jobService){
        this.jobService = jobService;
    }

    @GetMapping("")
    public ResponseEntity<ApiResponse<List<Job>>> getAll(){
        return jobService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Job>> getById(@PathVariable("id") Long id){
        return jobService.getById(id);
    }

    @PostMapping("")
    public ResponseEntity<ApiResponse<Job>> add(@RequestBody Job newJob){
        return jobService.add(newJob);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Job>> delete(@PathVariable("id") Long id){
        return jobService.delete(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Job>> update(@PathVariable("id") Long id, @RequestBody Job updatedJob){
        return jobService.update(id, updatedJob);
    }

}
