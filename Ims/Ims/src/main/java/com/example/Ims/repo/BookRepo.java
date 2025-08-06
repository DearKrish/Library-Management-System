package com.example.Ims.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Ims.entity.Book;

public interface BookRepo extends JpaRepository<Book, Integer>{

}
