package com.example.Demo_jdbc_tutorial.controller;

import com.example.Demo_jdbc_tutorial.model.Tutorial;
import com.example.Demo_jdbc_tutorial.repository.TutorialRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/tutorials")
public class TutorialController {

    private final TutorialRepository tutorialRepository;

    @Autowired
    public TutorialController(TutorialRepository tutorialRepository) {
        this.tutorialRepository = tutorialRepository;
    }

    @GetMapping
    // Torniamo tutti i tutorial se non viene specificato un titolo,
    // altrimenti torniamo solo quelli che contengono il titolo specificato
    public ResponseEntity<List<Tutorial>> getAllTutorials(@RequestParam(required = false) String title) {
        List<Tutorial> tutorials = new ArrayList<>();
        if (title == null)
            tutorials.addAll(tutorialRepository.findAll());
        else
            tutorials.addAll(tutorialRepository.findByTitleContaining(title));
        return ResponseEntity.ok(tutorials);
    }

    @GetMapping("/{id}")
    // Torniamo il tutorial con l'id specificato,
    // altrimenti torniamo un 404
    public ResponseEntity<Tutorial> getTutorialById(@PathVariable long id) {
        Tutorial tutorial = tutorialRepository.findById(id);
        if (tutorial == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(tutorial);
    }

    @PostMapping
    // Creiamo un nuovo tutorial
    public ResponseEntity<String> createTutorial(@RequestBody Tutorial tutorial) {
        tutorialRepository.save(tutorial);
        return ResponseEntity.ok("Tutorial created successfully!");
    }

    @PutMapping("/{id}")
    // Aggiorniamo il tutorial con l'id specificato
    // Se non esiste, torniamo un 404
    public ResponseEntity<String> updateTutorial(@PathVariable long id, @RequestBody Tutorial modifiedTutorial) {
        Tutorial tutorial = tutorialRepository.findById(id);
        if (tutorial == null) return ResponseEntity.notFound().build();

        tutorial.setTitle(modifiedTutorial.getTitle());
        tutorial.setDescription(modifiedTutorial.getDescription());
        tutorial.setPublished(modifiedTutorial.isPublished());

        return ResponseEntity.ok("Tutorial modified!");
    }

    @DeleteMapping("/{id}")
    // Se non esiste, torniamo un 404
    // Altrimenti, eliminiamo il tutorial con l'id specificato
    public ResponseEntity<String> deleteTutorial(@PathVariable long id) {
        int result = tutorialRepository.deleteById(id);
        if (result == 0) return ResponseEntity.notFound().build();
        return ResponseEntity.ok("Tutorial deleted!");
    }
}
