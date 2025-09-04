package com.example.controller;

import com.example.dto.TutorialDTO;
import com.example.entity.Tutorial;
import com.example.exception.ResourceNotFoundException;
import com.example.service.TutorialService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
public class TutorialController {
    @Autowired
    private TutorialService tutorialService;

    @PostMapping
    public ResponseEntity<TutorialDTO> createTutorial(@RequestBody @Valid TutorialDTO tutorialDTO) {
        if (tutorialDTO.getTitle() == null || tutorialDTO.getTitle().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        TutorialDTO created = tutorialService.createTutorial(tutorialDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }
    @GetMapping("{id}")
    public ResponseEntity<TutorialDTO> getTutorialById(@PathVariable Long id) {
        TutorialDTO tutorial = tutorialService.getTutorialById(id); // May throw ResourceNotFoundException
        return new ResponseEntity<>(tutorial, HttpStatus.OK);
    }
    @GetMapping("tutorials")
    public ResponseEntity<List<TutorialDTO>> getAllTutorials() {
        List<TutorialDTO> tutorials = tutorialService.getAllTutorials();
        return new ResponseEntity<>(tutorials, HttpStatus.OK);
    }
    @PutMapping("{id}")
    public ResponseEntity<TutorialDTO> updateTutorial(@PathVariable Long id, @RequestBody  TutorialDTO tutorialDTO) {
        if (tutorialDTO.getTitle() == null || tutorialDTO.getTitle().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        TutorialDTO updated = tutorialService.updateTutorial(id, tutorialDTO); // May throw ResourceNotFoundException
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteTutorialById(@PathVariable  Long id) {
        String message = tutorialService.deleteTutorialById(id); // May throw ResourceNotFoundException
        return new ResponseEntity<>(message, HttpStatus.OK);
    }
    @DeleteMapping
    public ResponseEntity<String> deleteAllTutorials() {
        String message = tutorialService.deleteAllTutorials();
        return new ResponseEntity<>(message, HttpStatus.OK);
    }

    @GetMapping("published")
    public ResponseEntity<List<Tutorial>> findPublished() {
        List<Tutorial> tutorials = tutorialService.findpublishedTutorials();
        if (tutorials.isEmpty()) {
            throw new ResourceNotFoundException("Tutorials", "published", true);
        }
        return new ResponseEntity<>(tutorials, HttpStatus.OK);


    }}
