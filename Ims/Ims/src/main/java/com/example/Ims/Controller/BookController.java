package com.example.Ims.Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Flow.Publisher;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.Ims.Service.AuthorService;
import com.example.Ims.Service.BookService;
import com.example.Ims.Service.CategoryService;
import com.example.Ims.Service.PublishersService;
import com.example.Ims.entity.Author;
import com.example.Ims.entity.Book;
import com.example.Ims.entity.Category;
import com.example.Ims.entity.Publishers;

@RestController
@RequestMapping("/api/book")
public class BookController {

	@Autowired
	private BookService bookService;

	@Autowired
	private AuthorService authorService;
	@Autowired
	private CategoryService categoryService;
	@Autowired
	private PublishersService publishersService;

	@GetMapping
	public ResponseEntity<List<Book>> getAllBooks() {
		List<Book> books = bookService.getAllBooks();
		return ResponseEntity.ok(books);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Book> getBook(@PathVariable int id) {
		Book book = bookService.getBooksById(id);
		if (book == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(book);
	}

	@PostMapping
	public ResponseEntity<Book> saveBook(@RequestBody Book book) {
		List<Author> authors = new ArrayList<Author>();
		for (Author author : book.getAuthors()) {
			Author foundauthor = authorService.getAuthorById(author.getId());
			if (foundauthor == null) {
				return ResponseEntity.notFound().build();
			}
			authors.add(foundauthor);
		}
		book.setAuthors(authors);

		List<Category> categorys = new ArrayList<Category>();
		for (Category category : book.getCategory()) {
			Category foundauthor = categoryService.getCategoryById(category.getId());
			if (foundauthor == null) {
				return ResponseEntity.notFound().build();
			}
			categorys.add(foundauthor);
		}
		book.setCategory(categorys);
		List<Publishers> publishers = new ArrayList<>();
		for (Publishers publisher : book.getPublishers()) {
			Publishers foundPublisher = publishersService.getPublisherById(publisher.getId());
			if (foundPublisher == null) {
				return ResponseEntity.notFound().build();
			}
			publishers.add(foundPublisher);
		}
		book.setPublishers(publishers);
		Book createdBook = bookService.saveOrUpdataBooks(book);
		return ResponseEntity.status(HttpStatus.CREATED).body(createdBook);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Book> updateBook(@PathVariable int id, @RequestBody Book book) {
		Book existingBook = bookService.getBooksById(id);
		if (existingBook == null) {
			return ResponseEntity.notFound().build();
		}
		book.setId(id);
		Book updatedBook = bookService.saveOrUpdataBooks(book);
		return ResponseEntity.ok(updatedBook);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteBook(@PathVariable int id) {
		Book book = bookService.getBooksById(id);
		if (book == null) {
			return ResponseEntity.notFound().build();
		}
		bookService.deleteAuthorById(id);
		return ResponseEntity.noContent().build();
	}
}
