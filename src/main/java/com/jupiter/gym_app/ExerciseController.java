package com.jupiter.gym_app;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class ExerciseController {

    private final ExerciseService exerciseService;

    public ExerciseController(ExerciseService exerciseService){
        this.exerciseService = exerciseService;
    }




    @GetMapping("/api/exercises")
    public List<Exercise> getAllExercises(){
        return  exerciseService.getAllExercises();
    }
    @PostMapping("/api/exercises")
    public void createExercise(@Valid @RequestBody Exercise newExercise){
        exerciseService.addExercise(newExercise);
    }
    @PutMapping("/api/exercises/{id}")
    public void updateExercise(@PathVariable String id, @Valid @RequestBody Exercise updatedExercise){
        exerciseService.updateExercise(id, updatedExercise);
    }
    @DeleteMapping("/api/exercises/{id}")
    public void deleteExercise(@PathVariable String id) {
        exerciseService.deleteExercise(id);
    }
    @GetMapping("/api/exercises/muscle/{muscleGroup}")
    public List getExercisesByMuscleGroup(@PathVariable MuscleGroup muscleGroup) {
        return exerciseService.getExercisesByMuscleGroup(muscleGroup);
    }
}

