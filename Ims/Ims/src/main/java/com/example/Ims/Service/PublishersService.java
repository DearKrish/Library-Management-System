package com.example.Ims.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Ims.entity.Publishers;
import com.example.Ims.repo.PublisherRepo;

@Service
public class PublishersService {

    @Autowired
    private PublisherRepo publisherRepo;

    public List<Publishers> getAllPublishers() {
        return publisherRepo.findAll();
    }

    public Publishers getPublisherById(int id) {
        return publisherRepo.findById(id).orElse(null);
    }

    public Publishers saveOrUpdatePublisher(Publishers publisher) {
        return publisherRepo.save(publisher);
    }

    public void deletePublisherById(int id) {
        publisherRepo.deleteById(id);
    }
}
