package com.projectboard.repository;

import com.projectboard.model.ProjectIdea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectIdeaRepository extends JpaRepository<ProjectIdea, Integer> {
}