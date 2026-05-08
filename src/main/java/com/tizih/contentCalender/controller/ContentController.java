package com.tizih.contentCalender.controller;

import com.tizih.contentCalender.repository.ContentCollectionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

    @Autowired
    public ContentController(ContentCollectionRepository repository){
        this.repository = repository;
    }



}












