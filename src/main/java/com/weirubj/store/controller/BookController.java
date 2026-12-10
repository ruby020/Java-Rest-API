package com.weirubj.store.controller;

import java.net.URI;
import java.util.List;

// could use import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.weirubj.store.model.Book;

// http://localhost:8080/books

import com.weirubj.store.repository.BookRepository;

@RestController
@RequestMapping("/books")
@CrossOrigin(origins = "http://localhost:5173")
public class BookController {
	private final BookRepository repo;

	// Dependency injection
	// (https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html)
	public BookController(BookRepository repo) {
		this.repo = repo;
	}

	// Routes

	// GET all books (200)
	@GetMapping
	public ResponseEntity<List<Book>> getAll() {
		return ResponseEntity.ok(repo.findAll());
	}

	// GET by id (200)
	@GetMapping("/{id}")
	public ResponseEntity<Book> getBy(@PathVariable Long id) {
		return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	// POST (201)
	@PostMapping
	public ResponseEntity<Book> create(@RequestBody Book book) {
		book.setId(null);
		Book saved = repo.save(book);

		return ResponseEntity.created(URI.create("/books/" + saved.getId())).body(saved);
	}

	// PUT (200 or 404 if it doesn't exist in the DB)
	@PutMapping("/{id}")
	public ResponseEntity<Book> update(@PathVariable Long id, @RequestBody Book book) {
		if (!repo.existsById(id)) {
			return ResponseEntity.notFound().build();
		}

		book.setId(id);
		return ResponseEntity.ok(repo.save(book));
	}

	// DELETE (204 or 404 if it doesn't exist in the DB)
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		if (!repo.existsById(id)) {
			return ResponseEntity.notFound().build();
		}

		repo.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}
