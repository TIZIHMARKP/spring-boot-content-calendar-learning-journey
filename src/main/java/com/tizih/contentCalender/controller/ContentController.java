package com.tizih.contentCalender.controller;

import com.tizih.contentCalender.model.Content;
import com.tizih.contentCalender.model.Status;
import com.tizih.contentCalender.repository.ContentCollectionRepository;
import com.tizih.contentCalender.repository.ContentRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/content")
@CrossOrigin
public class ContentController {

//    private ContentCollectionRepository repository;
//
//    public ContentController(ContentCollectionRepository contentCollectionRepository){
//        this.repository = contentCollectionRepository;
//    }

    // == using the "final" keyword, the code above can be written as follows ==

    private final ContentRepository repository;

    public ContentController(ContentRepository repository){
        this.repository = repository;
    }

    // make a request and find all the pieces of content in the system
    @GetMapping("")
    public List<Content> findAll(){
        return repository.findAll();

    }

//    Getting a content by ID
    @GetMapping("/{id}")
    public Content findById(@PathVariable Integer id){
        return repository.findById(id).orElseThrow(  // orElseThrow is used to handling errors
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Content NOt Found"));
    }

    // Creating a resource
    @ResponseStatus(HttpStatus.CREATED)  // to have a better indication when a resource is created. 201
    @PostMapping("")   // Incase no path is included, it use the 1st path above
    public void create(@Valid @RequestBody Content content){
        repository.save(content);
    }

    // Updating a resource
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PutMapping("/{id}")
    public void update(@RequestBody Content content, Integer id){
        if(repository.existsById(id)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Content NOt Found");
        }
        repository.save(content);
    }

    // Deleting a resource
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id){
        repository.deleteById(id);
    }

    @GetMapping("/filter/{keyword}")
    public List<Content> findByTitle(@PathVariable String keyword){
        return repository.findAllByTitleContains(keyword);
    }

    @GetMapping("/filter/status/{status}")
    public List<Content> findByStatus(@PathVariable Status status){
        return repository.listByStatus(status);
    }




}












