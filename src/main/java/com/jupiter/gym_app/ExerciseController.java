package com.jupiter.gym_app; // Adjust this if your controller is inside a specific sub-folder like com.jupiter.gym_app.controller

import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/exercises") // This establishes the base URL for every method below it
public class ExerciseController {

    private final ExerciseService exerciseService;

    public ExerciseController(ExerciseService exerciseService){
        this.exerciseService = exerciseService;
    }

    @GetMapping
    public List<Exercise> getAllExercises(@RequestAttribute("userId") String userId){
        return exerciseService.getAllExercises(userId);
    }

    @PostMapping
    public void createExercise(@RequestAttribute("userId") String userId, @Valid @RequestBody Exercise newExercise) {
        exerciseService.addExercise(newExercise, userId);
    }

    @PutMapping("/{id}")
    public void updateExercise(@PathVariable String id, @RequestAttribute("userId") String userId, @Valid @RequestBody Exercise updatedExercise){
        exerciseService.updateExercise(id, userId, updatedExercise);
    }

    @DeleteMapping("/{id}")
    public void deleteExercise(@PathVariable String id, @RequestAttribute("userId") String userId) {
        exerciseService.deleteExercise(id, userId);
    }

    @GetMapping("/muscle/{muscleGroup}")
    public List<Exercise> getExercisesByMuscleGroup(@PathVariable MuscleGroup muscleGroup) {
        return exerciseService.getExercisesByMuscleGroup(muscleGroup);
    }
}

