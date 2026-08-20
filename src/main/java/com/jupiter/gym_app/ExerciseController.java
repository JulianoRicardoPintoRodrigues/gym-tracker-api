package com.jupiter.gym_app;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ExerciseController {

    private final ExerciseService exerciseService;

    public ExerciseController(ExerciseService exerciseService){
        this.exerciseService = exerciseService;
    }




    @GetMapping("/api/exercises")
    public List<Exercise> getAllExercises(@RequestAttribute("userId") String userId){
        return  exerciseService.getAllExercises(userId);
    }
    @PostMapping("/api/exercises")
    public void createExercise(@RequestAttribute("userId") String userId, @Valid @RequestBody Exercise newExercise) {
        exerciseService.addExercise(newExercise, userId);
    }
    @PutMapping("/api/exercises/{id}")
    public void updateExercise(@PathVariable String id, @RequestAttribute("userId") String userId, @Valid @RequestBody Exercise updatedExercise){
        exerciseService.updateExercise(id, userId, updatedExercise);
    }
    @DeleteMapping("/api/exercises/{id}")
    public void deleteExercise(@PathVariable String id, @RequestAttribute("userId") String userId) {
        exerciseService.deleteExercise(id, userId);
    }
    @GetMapping("/api/exercises/muscle/{muscleGroup}")
    public List getExercisesByMuscleGroup(@PathVariable MuscleGroup muscleGroup) {
        return exerciseService.getExercisesByMuscleGroup(muscleGroup);
    }
}

