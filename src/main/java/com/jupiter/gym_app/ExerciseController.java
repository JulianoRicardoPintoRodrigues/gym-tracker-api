package com.jupiter.gym_app;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestHeader;
import java.util.List;

@RestController
public class ExerciseController {

    private final ExerciseService exerciseService;

    public ExerciseController(ExerciseService exerciseService){
        this.exerciseService = exerciseService;
    }




    @GetMapping("/api/exercises")
    public List<Exercise> getAllExercises(@RequestHeader("User-Id") String userId){
        return  exerciseService.getAllExercises(userId);
    }
    @PostMapping("/api/exercises")
    public void createExercise(@RequestHeader("User-Id") String userId, @Valid @RequestBody Exercise newExercise) {
        exerciseService.addExercise(newExercise, userId);
    }
    @PutMapping("/api/exercises/{id}")
    public void updateExercise(@PathVariable String id, @RequestHeader("User-Id") String userId, @Valid @RequestBody Exercise updatedExercise){
        exerciseService.updateExercise(id, userId, updatedExercise);
    }
    @DeleteMapping("/api/exercises/{id}")
    public void deleteExercise(@PathVariable String id, @RequestHeader("User-Id") String userId) {
        exerciseService.deleteExercise(id, userId);
    }
    @GetMapping("/api/exercises/muscle/{muscleGroup}")
    public List getExercisesByMuscleGroup(@PathVariable MuscleGroup muscleGroup) {
        return exerciseService.getExercisesByMuscleGroup(muscleGroup);
    }
}

