package entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Course {

    @Id
    private int courseId;

    private String title;
    private String duration;
    private double fee;

    // getters and setters
}