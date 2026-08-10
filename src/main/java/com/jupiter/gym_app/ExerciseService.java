package com.jupiter.gym_app;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ExerciseService {

    private final ExerciseRepository repository;

    public ExerciseService(ExerciseRepository repository) {
        this.repository = repository;
    }

    // 1. GET ALL
    public List<Exercise> getAllExercises(String userId) {
        return repository.findByUserIdOrIsGlobalTrue(userId);
    }

    // 2. CREATE
    public void addExercise(Exercise newExercise, String userId) {
        newExercise.setUserId(userId);
        newExercise.setGlobal(false);
        repository.save(newExercise);
    }

    // 3. UPDATE (We will secure this with User IDs next!)
    public void updateExercise(String id, String userId, Exercise updatedExercise) {
        Exercise existingExercise = repository.findById(id).orElseThrow(() -> new RuntimeException("Exercise not found"));
        if (existingExercise.getUserId().equals(userId)) {
            updatedExercise.setId(id);
            updatedExercise.setUserId(userId);
            updatedExercise.setGlobal(false);
            repository.save(updatedExercise);
        } else {
            throw new RuntimeException("Security Alert: You cannot edit someone else's exercise!");
        }
    }

    // 4. DELETE (We will secure this with User IDs next!)
    public void deleteExercise(String id, String userId) {
        Exercise existingExercise = repository.findById(id).orElseThrow(() -> new RuntimeException("Exercise not found"));
        if (existingExercise.getUserId().equals(userId)) {
            repository.deleteById(id);
        } else {
            throw new RuntimeException("Security Alert: You cannot delete someone else's exercise!");
        }
    }
    // Fetch exercises by a specific muscle group
    public List<Exercise> getExercisesByMuscleGroup(MuscleGroup muscleGroup) {
        return repository.findByMuscleGroup(muscleGroup);
    }
}
