package com.example.Ims.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Ims.entity.Author;

public interface AuthorRepo extends JpaRepository<Author, Integer> {

}
