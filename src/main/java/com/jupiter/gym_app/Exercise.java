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
    private String userId;
    private boolean isGlobal;

    public Exercise(){

    }

    public Exercise(String id, String name, MuscleGroup muscleGroup, Equipment equipment, boolean isGlobal) {
        this.name = name;
        this.muscleGroup = muscleGroup;
        this.equipment = equipment;
        this.isGlobal = true;
        this.userId = "SYSTEM";
    }

    public Exercise(String name, MuscleGroup muscleGroup, Equipment equipment, String userId) {
        this.name = name;
        this.muscleGroup = muscleGroup;
        this.equipment = equipment;
        this.isGlobal = false;
        this.userId = userId;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public MuscleGroup getMuscleGroup() { return muscleGroup; }
    public Equipment getEquipment() { return equipment; }
    public void setId(String id) {
        this.id = id;
    }
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public boolean isGlobal() { return isGlobal; }
    public void setGlobal(boolean global) { isGlobal = global; }

}
