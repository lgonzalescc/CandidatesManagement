package com.seek.domain.model;

import java.time.LocalDate;

public class Candidate {
    private Long id;
    private String name;
    private String lastName;
    private Integer age;
    private LocalDate birthDate;

    public Candidate(String name, String lastName, Integer age, LocalDate birthDate) {
        this(null, name, lastName, age, birthDate);
    }

    public Candidate(Long id, String name, String lastName, Integer age, LocalDate birthDate) {
        this.id = id;
        this.name = name;
        this.lastName = lastName;
        this.age = age;
        this.birthDate = birthDate;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLastName() {
        return lastName;
    }

    public Integer getAge() {
        return age;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }
}
