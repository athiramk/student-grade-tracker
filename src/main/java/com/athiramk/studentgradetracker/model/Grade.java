package com.athiramk.studentgradetracker.model;

import jakarta.persistence.*;

@Entity
@Table(name = "grades")
public class Grade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String subject;
    private int score;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    // getters and setters
    public Long getId()                    { return id; }
    public void setId(Long id)             { this.id = id; }

    public String getSubject()             { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public int getScore()                  { return score; }
    public void setScore(int score)        { this.score = score; }

    public Student getStudent()            { return student; }
    public void setStudent(Student student){ this.student = student; }
}