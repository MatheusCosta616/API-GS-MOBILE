package com.example.demo.service;

import com.example.demo.dto.GoalCreateDto;
import com.example.demo.model.Goal;
import com.example.demo.repository.GoalRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class GoalService {

    private final GoalRepository goalRepository;

    public GoalService(GoalRepository goalRepository) {
        this.goalRepository = goalRepository;
    }

    public List<Goal> getAllGoals(UUID userId) {
        return goalRepository.findByUserId(userId);
    }

    public Goal createGoal(GoalCreateDto dto, UUID userId) {
        Goal goal = new Goal();
        goal.setUserId(userId);
        goal.setTitle(dto.getTitle());
        goal.setDue(dto.getDue() != null ? dto.getDue() : LocalDateTime.now().plusDays(7).toString());
        goal.setTrackId(dto.getTrackId());
        goal.setRecurring(dto.getRecurring());
        goal.setDone(false);
        
        return goalRepository.save(goal);
    }

    public void deleteGoal(UUID id) {
        goalRepository.deleteById(id);
    }
}
