package com.projectboard.controller;

import com.projectboard.model.Comment;
import com.projectboard.model.ProjectIdea;
import com.projectboard.model.User;
import com.projectboard.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return projectService.getAllUsers();
    }

    @PostMapping("/users")
    public User createUser(@RequestBody User user) {
        return projectService.saveUser(user);
    }

    @GetMapping("/ideas")
    public List<ProjectIdea> getAllIdeas() {
        return projectService.getAllIdeas();
    }

    @PostMapping("/ideas")
    public ProjectIdea createIdea(@RequestBody ProjectIdea idea) {
        return projectService.saveIdea(idea);
    }

    @GetMapping("/ideas/{id}")
    public ResponseEntity<ProjectIdea> getIdeaById(@PathVariable Integer id) {
        Optional<ProjectIdea> idea = projectService.findIdeaById(id);
        return idea.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/ideas/{id}/upvote")
    public ResponseEntity<ProjectIdea> upvoteIdea(@PathVariable Integer id) {
        ProjectIdea updatedIdea = projectService.upvoteIdea(id);
        if (updatedIdea != null) {
            return ResponseEntity.ok(updatedIdea);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/ideas/{id}/comments")
    public ResponseEntity<Comment> addComment(@PathVariable Integer id, @RequestBody Comment comment) {
        Optional<ProjectIdea> ideaOpt = projectService.findIdeaById(id);
        if (ideaOpt.isPresent()) {
            comment.setProjectIdea(ideaOpt.get());
            Comment savedComment = projectService.saveComment(comment);
            return new ResponseEntity<>(savedComment, HttpStatus.CREATED);
        }
        return ResponseEntity.notFound().build();
    }
}