package com.example.firstjobapp.job;

import com.example.firstjobapp.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface IJobService {
    ResponseEntity<ApiResponse<List<Job>>> getAll();
    ResponseEntity<ApiResponse<Job>> getById(Long id);
    ResponseEntity<ApiResponse<Job>> add(Job newJob);
    ResponseEntity<ApiResponse<Job>> delete(Long id);
    ResponseEntity<ApiResponse<Job>> update(Long id, Job updatedJob);
}
