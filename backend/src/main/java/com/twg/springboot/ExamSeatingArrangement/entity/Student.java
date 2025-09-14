package com.twg.springboot.ExamSeatingArrangement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(name = "roll_no", unique = true, nullable = false)
    private String rollNo;

    private String section;
    private String branch;
    private int year;

    public Student() {}

    public Student(String name, String rollNo, String section, String branch, int year) {
        this.name = name;
        this.rollNo = rollNo;
        this.section = section;
        this.branch = branch;
        this.year = year;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getRollNo() { return rollNo; }
    public void setRollNo(String rollNo) { this.rollNo = rollNo; }
    public String getSection() { return section; }
    public void setSection(String section) { this.section = section; }
    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
}
