package com.example.demo.dto;

import com.example.demo.model.Course;

import java.util.List;

public class CourseListResponse {
    private List<Course> data;

    public CourseListResponse(List<Course> data) {
        this.data = data;
    }

    // Getters and Setters
    public List<Course> getData() {
        return data;
    }

    public void setData(List<Course> data) {
        this.data = data;
    }
}
