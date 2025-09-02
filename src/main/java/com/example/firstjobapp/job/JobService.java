package com.example.firstjobapp.job;

import com.example.firstjobapp.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service("jobService")
public class JobService implements IJobService{
    private final List<Job> jobList;
    private Long nextId;

    public JobService(){
        jobList = new ArrayList<>();
        nextId = 1L;
    }

    @Override
    public ResponseEntity<ApiResponse<List<Job>>> getAll() {
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true, jobList, null));
    }

    @Override
    public ResponseEntity<ApiResponse<Job>> getById(Long id) {
        for(Job job : jobList){
            if(job.getId().equals(id)){
                return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true, job, null));
            }
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(false, null, "Job with Job Id : " + id + " Not Found"));
    }

    @Override
    public ResponseEntity<ApiResponse<Job>> add(Job newJob) {
        try{
            newJob.setId(nextId++);
            jobList.add(newJob);
            return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true, newJob, null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>(false, null, e.getLocalizedMessage()));
        }
    }

    @Override
    public ResponseEntity<ApiResponse<Job>> delete(Long id) {
        try{
            for(Job job : jobList){
                if(job.getId().equals(id)){
                    jobList.remove(job);
                    return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true, job, null));
                }
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>(false, null, e.getLocalizedMessage()));
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(false, null, "Job with Job Id : " + id + " Not Found"));
    }

    @Override
    public ResponseEntity<ApiResponse<Job>> update(Long id, Job updatedJob) {
        try{
            for(Job job : jobList){
                if(job.getId().equals(id)){
                    job.setId(updatedJob.getId());
                    job.setTitle(updatedJob.getTitle());
                    job.setMaxSalary(updatedJob.getMaxSalary());
                    job.setMinSalary(updatedJob.getMinSalary());
                    job.setLocation(updatedJob.getLocation());
                    return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true, job, null));
                }
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>(false, null, e.getLocalizedMessage()));
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(false, null, "Job with Job Id : " + id + " Not Found"));
    }
}
