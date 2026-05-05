package com.cozatech.softwareengineers;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
public class SoftwareEngineerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //declare the model or entity class
    private Integer id;
    private String name;
    private String techStack; //map the techStack to match the tech_stack in the DB//

    //generate empty constructor
    public SoftwareEngineerEntity() {
    }

    public SoftwareEngineerEntity(Integer id, String name, String techStack) {
        this.id = id;
        this.name = name;
        this.techStack = techStack;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTechStack() {
        return techStack;
    }

    public void setTechStack(String techStack) {
        this.techStack = techStack;
    }

    //implement the equals and hashCode

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SoftwareEngineerEntity that = (SoftwareEngineerEntity) o;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name) && Objects.equals(techStack, that.techStack);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, techStack);
    }
}