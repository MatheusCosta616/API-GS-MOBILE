package com.example.demo.dto;

import com.example.demo.enums.Level;

import java.util.List;

public class TrackCreateDto {
    private String title;
    private Level level;
    private List<String> skillsTarget;
    private int durationWeeks;
    private List<ModuleDto> modules;

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Level getLevel() {
        return level;
    }

    public void setLevel(Level level) {
        this.level = level;
    }

    public List<String> getSkillsTarget() {
        return skillsTarget;
    }

    public void setSkillsTarget(List<String> skillsTarget) {
        this.skillsTarget = skillsTarget;
    }

    public int getDurationWeeks() {
        return durationWeeks;
    }

    public void setDurationWeeks(int durationWeeks) {
        this.durationWeeks = durationWeeks;
    }

    public List<ModuleDto> getModules() {
        return modules;
    }

    public void setModules(List<ModuleDto> modules) {
        this.modules = modules;
    }

    public static class ModuleDto {
        private String title;
        private List<String> lessons;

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
    }
}
