package com.projectboard.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import java.util.Set;

@Entity
@Table(name = "tags")
public class Tag {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer tagId;

    @Column(nullable = false, unique = true, length = 50)
    private String name;

    @ManyToMany(mappedBy = "tags")
    @JsonIgnore
    private Set<ProjectIdea> projectIdeas;

    public Tag() {}

    // Getters and Setters
    public Integer getTagId() { return tagId; }
    public void setTagId(Integer tagId) { this.tagId = tagId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Set<ProjectIdea> getProjectIdeas() { return projectIdeas; }
    public void setProjectIdeas(Set<ProjectIdea> projectIdeas) { this.projectIdeas = projectIdeas; }
}