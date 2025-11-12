package com.example.demo.controller;

import com.example.demo.dto.GoalCreateDto;
import com.example.demo.dto.GoalListResponse;
import com.example.demo.model.Goal;
import com.example.demo.service.GoalService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/goals")
public class GoalController {

    private final GoalService goalService;

    public GoalController(GoalService goalService) {
        this.goalService = goalService;
    }

    @GetMapping
    public ResponseEntity<GoalListResponse> getAllGoals(Authentication authentication) {
        UUID userId = (UUID) authentication.getPrincipal();
        List<Goal> goals = goalService.getAllGoals(userId);
        return ResponseEntity.ok(new GoalListResponse(goals));
    }

    @PostMapping
    public ResponseEntity<Goal> createGoal(@RequestBody GoalCreateDto dto, Authentication authentication) {
        UUID userId = (UUID) authentication.getPrincipal();
        Goal goal = goalService.createGoal(dto, userId);
        return ResponseEntity.ok(goal);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGoal(@PathVariable UUID id) {
        goalService.deleteGoal(id);
        return ResponseEntity.noContent().build();
    }
}
