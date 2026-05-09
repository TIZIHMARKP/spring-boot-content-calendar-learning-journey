package com.tizih.contentCalender.controller;

import com.tizih.contentCalender.model.Content;
import com.tizih.contentCalender.repository.ContentCollectionRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/content")
public class ContentController {

//    private ContentCollectionRepository repository;
//
//    public ContentController(ContentCollectionRepository contentCollectionRepository){
//        this.repository = contentCollectionRepository;
//    }

    // == using the "final" keyword, the code above can be written as follows ==

    private final ContentCollectionRepository repository;

    public ContentController(ContentCollectionRepository repository){
        this.repository = repository;
    }

    // make a request and find all the pieces of content in the system
    @GetMapping("")
    public List<Content> findAll(){
        return repository.findAll();

    }

//    Getting a content by ID
    @GetMapping("/{id}")
    public Optional<Content> findById(@PathVariable Integer id){
        return repository.findById(id);
    }

}












