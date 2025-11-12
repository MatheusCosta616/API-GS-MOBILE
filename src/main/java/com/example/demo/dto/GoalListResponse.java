package com.example.demo.dto;

import com.example.demo.model.Goal;

import java.util.List;

public class GoalListResponse {
    private List<Goal> data;

    public GoalListResponse(List<Goal> data) {
        this.data = data;
    }

    // Getters and Setters
    public List<Goal> getData() {
        return data;
    }

    public void setData(List<Goal> data) {
        this.data = data;
    }
}
