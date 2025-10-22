package com.projectboard.service;

import com.projectboard.model.Comment;
import com.projectboard.model.ProjectIdea;
import com.projectboard.model.User;
import com.projectboard.repository.CommentRepository;
import com.projectboard.repository.ProjectIdeaRepository;
import com.projectboard.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ProjectIdeaRepository projectIdeaRepository;
    @Autowired
    private CommentRepository commentRepository;

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public ProjectIdea saveIdea(ProjectIdea idea) {
        return projectIdeaRepository.save(idea);
    }

    public List<ProjectIdea> getAllIdeas() {
        return projectIdeaRepository.findAll();
    }

    public Optional<ProjectIdea> findIdeaById(Integer id) {
        return projectIdeaRepository.findById(id);
    }

    public ProjectIdea upvoteIdea(Integer id) {
        Optional<ProjectIdea> ideaOpt = projectIdeaRepository.findById(id);
        if (ideaOpt.isPresent()) {
            ProjectIdea idea = ideaOpt.get();
            idea.setUpvotes(idea.getUpvotes() + 1);
            return projectIdeaRepository.save(idea);
        }
        return null;
    }

    public Comment saveComment(Comment comment) {
        return commentRepository.save(comment);
    }
}