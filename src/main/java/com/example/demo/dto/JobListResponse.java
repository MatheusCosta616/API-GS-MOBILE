package com.example.demo.dto;

import com.example.demo.model.Job;

import java.util.List;

public class JobListResponse {
    private List<Job> data;

    public JobListResponse(List<Job> data) {
        this.data = data;
    }

    // Getters and Setters
    public List<Job> getData() {
        return data;
    }

    public void setData(List<Job> data) {
        this.data = data;
    }
}
