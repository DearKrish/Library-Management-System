package com.example.Ims.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.Ims.Service.PublishersService;
import com.example.Ims.entity.Publishers;

@RestController
@RequestMapping("/api/publishers")
public class PublishersController {

    @Autowired
    private PublishersService publishersService;

    // GET all publishers
    @GetMapping
    public ResponseEntity<List<Publishers>> getAllPublishers() {
        List<Publishers> publishers = publishersService.getAllPublishers();
        return ResponseEntity.ok(publishers);
    }

    // GET publisher by ID
    @GetMapping("/{id}")
    public ResponseEntity<Publishers> getPublisherById(@PathVariable int id) {
        Publishers publisher = publishersService.getPublisherById(id);
        if (publisher == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(publisher);
    }

    // CREATE new publisher
    @PostMapping
    public ResponseEntity<Publishers> savePublisher(@RequestBody Publishers publisher) {
        Publishers createdPublisher = publishersService.saveOrUpdatePublisher(publisher);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPublisher);
    }

    // UPDATE existing publisher
    @PutMapping("/{id}")
    public ResponseEntity<Publishers> updatePublisher(@PathVariable int id, @RequestBody Publishers publisher) {
        Publishers existing = publishersService.getPublisherById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        publisher.setId(id); // Ensure the ID is correctly set
        Publishers updated = publishersService.saveOrUpdatePublisher(publisher);
        return ResponseEntity.ok(updated);
    }

    // DELETE publisher
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePublisher(@PathVariable int id) {
        Publishers existing = publishersService.getPublisherById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        publishersService.deletePublisherById(id);
        return ResponseEntity.noContent().build();
    }
}
