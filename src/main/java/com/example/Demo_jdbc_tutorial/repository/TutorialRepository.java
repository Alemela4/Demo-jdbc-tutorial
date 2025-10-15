package com.example.Demo_jdbc_tutorial.repository;

import com.example.Demo_jdbc_tutorial.model.Tutorial;

import java.util.List;

public interface TutorialRepository {

    int save(Tutorial tutorial);

    int update(Tutorial tutorial);

    Tutorial findById(Long id);

    int deleteById(Long id);

    List<Tutorial> findAll();

    List<Tutorial> findAllPublished(boolean published);

    List<Tutorial> findByTitleContaining(String title);

    int deleteAll();
}
