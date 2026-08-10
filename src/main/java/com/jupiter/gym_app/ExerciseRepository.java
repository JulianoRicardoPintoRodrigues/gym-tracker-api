package com.jupiter.gym_app;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ExerciseRepository  extends MongoRepository<Exercise, String> {
    List findByMuscleGroup(MuscleGroup muscleGroup);
    List findByUserIdOrIsGlobalTrue (String userID);
}
