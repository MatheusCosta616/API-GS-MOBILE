package com.example.demo.model;

import com.example.demo.enums.Level;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "tracks")
public class Track {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    @Column(nullable = false)
    private String title;
    
    @ElementCollection
    @CollectionTable(name = "track_skills", joinColumns = @JoinColumn(name = "track_id"))
    @Column(name = "skill")
    private List<String> skillsTarget = new ArrayList<>();
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Level level;
    
    @Column(nullable = false)
    private int durationWeeks;
    
    @OneToMany(mappedBy = "track", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TrackModule> modules = new ArrayList<>();

    // Getters and Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<String> getSkillsTarget() {
        return skillsTarget;
    }

    public void setSkillsTarget(List<String> skillsTarget) {
        this.skillsTarget = skillsTarget;
    }

    public Level getLevel() {
        return level;
    }

    public void setLevel(Level level) {
        this.level = level;
    }

    public int getDurationWeeks() {
        return durationWeeks;
    }

    public void setDurationWeeks(int durationWeeks) {
        this.durationWeeks = durationWeeks;
    }

    public List<TrackModule> getModules() {
        return modules;
    }

    public void setModules(List<TrackModule> modules) {
        this.modules = modules;
    }
}
