package com.example.Ims.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Ims.entity.Category;

public interface CategoryRepo extends JpaRepository<Category, Integer> {

}
