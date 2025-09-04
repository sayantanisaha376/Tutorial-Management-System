package com.example.service.impl;

import com.example.dto.TutorialDTO;
import com.example.entity.Tutorial;
import com.example.exception.ResourceNotFoundException;
import com.example.repository.TutorialRepository;
import com.example.service.TutorialService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class TutorialServiceImpl implements TutorialService {

    private final TutorialRepository tutorialRepository;

    @Autowired
    private ModelMapper modelMapper;
    public TutorialServiceImpl(TutorialRepository tutorialRepository) {
        this.tutorialRepository = tutorialRepository;
    }

    @Override
    public TutorialDTO createTutorial(TutorialDTO tutorialDTO) {
        Tutorial tutorial = modelMapper.map(tutorialDTO, Tutorial.class);
        Tutorial savedTutorial = tutorialRepository.save(tutorial);
        return modelMapper.map(tutorialRepository.save(tutorial), TutorialDTO.class);

    }
    @Override
    public TutorialDTO getTutorialById(Long id) {
        Tutorial tutorial = tutorialRepository.findById(id).orElseThrow(()->
                new ResourceNotFoundException("Tutorials","id",id));
        return modelMapper.map(tutorial, TutorialDTO.class);
    }

    @Override
    public List<TutorialDTO> getAllTutorials() {
        List<Tutorial> tutorials = tutorialRepository.findAll();
        return tutorials.stream().
                map(x -> modelMapper.map(x, TutorialDTO.class)).toList();
    }

    @Override
    public TutorialDTO updateTutorial(Long id, TutorialDTO tutorialDTO) {
        Tutorial tutorial1 = tutorialRepository.findById(id).get();
        tutorial1.setTitle(tutorialDTO.getTitle());
        tutorial1.setDescription(tutorialDTO.getDescription());
        Tutorial savedTutorial = tutorialRepository.save(tutorial1);
        return modelMapper.map(savedTutorial, TutorialDTO.class);

    }

    @Override
    public String deleteTutorialById(Long id) {
        tutorialRepository.deleteById(id);
        return "Deleted tutorial";
    }

    @Override
    public String deleteAllTutorials() {
        tutorialRepository.deleteAll();
        return "Deleted all Tutorials";
    }

    @Override
    public List<Tutorial> findpublishedTutorials() {
        List<Tutorial> tutorials = tutorialRepository.findByPublished(true);
        return tutorials;
    }




}
