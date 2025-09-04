package com.example.service;

import com.example.dto.TutorialDTO;
import com.example.entity.Tutorial;
import org.springframework.stereotype.Service;

import java.util.List;


public interface TutorialService {
    TutorialDTO createTutorial(TutorialDTO tutorialDTO);
    TutorialDTO getTutorialById(Long id);
    List<TutorialDTO> getAllTutorials();
    TutorialDTO updateTutorial(Long id,TutorialDTO tutorialDTO);
    String deleteTutorialById(Long id);
    String deleteAllTutorials();
    List<Tutorial> findpublishedTutorials();


}
