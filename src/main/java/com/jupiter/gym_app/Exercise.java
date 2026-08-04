package com.jupiter.gym_app;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "exercises")
public class Exercise {

    @Id
    private String id;
    @NotBlank(message = "Exercise name cannot be empty!")
    private String name;
    private MuscleGroup muscleGroup;
    private Equipment equipment;

    public Exercise(){

    }

    public Exercise(String id, String name, MuscleGroup muscleGroup, Equipment equipment) {
        this.id = id;
        this.name = name;
        this.muscleGroup = muscleGroup;
        this.equipment = equipment;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public MuscleGroup getMuscleGroup() { return muscleGroup; }
    public Equipment getEquipment() { return equipment; }
    public void setId(String id) {
        this.id = id;
    }

}
