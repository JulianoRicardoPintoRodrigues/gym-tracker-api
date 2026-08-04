package com.jupiter.gym_app;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ExerciseService {

    private final ExerciseRepository repository;

    //Constructor
    public ExerciseService(ExerciseRepository repository){
        this.repository = repository;
    }

    //Function return all
    public List<Exercise> getAllExercises(){
        return repository.findAll();
    }
    public void addExercise(Exercise newExercise){
        repository.save(newExercise);
    }
    public void updateExercise(String id, Exercise updatedExercise){
        updatedExercise.setId(id);
        repository.save(updatedExercise);
    }
    public void deleteExercise(String id){
        repository.deleteById(id);
    }
    public List getExercisesByMuscleGroup(MuscleGroup muscleGroup) {
        return repository.findByMuscleGroup(muscleGroup);
    }
}
