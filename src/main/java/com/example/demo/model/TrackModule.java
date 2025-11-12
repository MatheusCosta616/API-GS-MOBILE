package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "track_modules")
public class TrackModule {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    @ManyToOne
    @JoinColumn(name = "track_id", nullable = false)
    @JsonIgnore
    private Track track;
    
    @Column(nullable = false)
    private String title;
    
    @ElementCollection
    @CollectionTable(name = "track_module_lessons", joinColumns = @JoinColumn(name = "module_id"))
    @Column(name = "lesson")
    private List<String> lessons = new ArrayList<>();

    // Getters and Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Track getTrack() {
        return track;
    }

    public void setTrack(Track track) {
        this.track = track;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<String> getLessons() {
        return lessons;
    }

    public void setLessons(List<String> lessons) {
        this.lessons = lessons;
    }
    
    @Transient
    public UUID getTrackId() {
        return track != null ? track.getId() : null;
    }
}
