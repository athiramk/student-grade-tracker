package com.athiramk.studentgradetracker.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int age;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    private List<Grade> grades = new ArrayList<>();

    // getters and setters
    public Long getId()                  { return id; }
    public void setId(Long id)           { this.id = id; }

    public String getName()              { return name; }
    public void setName(String name)     { this.name = name; }

    public int getAge()                  { return age; }
    public void setAge(int age)          { this.age = age; }

    public List<Grade> getGrades()       { return grades; }
    public void setGrades(List<Grade> grades) { this.grades = grades; }
}