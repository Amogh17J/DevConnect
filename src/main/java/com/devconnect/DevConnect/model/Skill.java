package com.devconnect.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "skills",
       uniqueConstraints = @UniqueConstraint(columnNames = "name",
                                             name = "uk_skills_name"))
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; ̰ ̰

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 50)
    private String category;

    @ManyToMany(mappedBy = "skills")
    @com.fasterxml.jackson.annotation.JsonIgnore
    private List<Developer> developers = new ArrayList<>();

    public Skill() {}

    public Skill(String name, String category) {
        this.name = name;
        this.category = category;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public List<Developer> getDevelopers() { return developers; }
}