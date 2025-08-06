package com.example.Ims.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Ims.entity.Book;
import com.example.Ims.entity.Category;
import com.example.Ims.repo.CategoryRepo;


	@Service
	public class CategoryService {
		@Autowired
		private CategoryRepo categoryRepo;
		
		public List<Category> getAllCategory(){
			return categoryRepo.findAll();
			
		}
		public Category getCategoryById(int id) {
			return categoryRepo.findById(id).orElse(null);
		}
		public  Category saveOrUpdataCategory(Category category) {
			return categoryRepo.save( category);
			
		}
		public void deleteCategoryById(int id) {
			categoryRepo.findById(id).orElse(null);
			categoryRepo.deleteById(id);
			
		}

	}




