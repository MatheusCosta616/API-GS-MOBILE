package com.example.demo.dto;

import com.example.demo.model.Track;

import java.util.List;

public class TrackListResponse {
    private List<Track> data;

    public TrackListResponse(List<Track> data) {
        this.data = data;
    }

    // Getters and Setters
    public List<Track> getData() {
        return data;
    }

    public void setData(List<Track> data) {
        this.data = data;
    }
}
