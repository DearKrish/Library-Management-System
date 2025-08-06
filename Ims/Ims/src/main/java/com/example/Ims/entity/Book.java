package com.example.Ims.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="books")
@Data
@NoArgsConstructor
public class Book {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id ;
	@Column
	private  String name;
	
	@ManyToMany
	@JoinTable(name = "books_authors" , 
	joinColumns = {@JoinColumn(name ="book_id")},
	inverseJoinColumns = {@JoinColumn(name ="author_id")})
	private List<Author> authors;
	@ManyToMany
	@JoinTable(name = "books_categories", joinColumns = {@JoinColumn(name ="book_id")},
			inverseJoinColumns = {@JoinColumn(name ="category_id")})
	private List<Category> category;
	@ManyToMany
	@JoinTable(name = "books_publishers", joinColumns = {@JoinColumn(name ="book_id")},
	inverseJoinColumns = {@JoinColumn(name ="publisher_id")})
	private List<Publishers> publishers;
 

}
