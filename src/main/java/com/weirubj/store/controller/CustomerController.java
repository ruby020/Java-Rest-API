package com.weirubj.store.controller;

import java.net.URI;
import java.util.List;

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

import com.weirubj.store.model.Customer;

// http://localhost:8080/customers

import com.weirubj.store.repository.CustomerRepository;

@RestController
@RequestMapping("/customers")
@CrossOrigin(origins = "http://localhost:5173")
public class CustomerController {
	private final CustomerRepository repo;

	public CustomerController(CustomerRepository repo) {
		this.repo = repo;
	}

	// Routes

	// GET all customers (200)
	@GetMapping
	public ResponseEntity<List<Customer>> getAll() {
		return ResponseEntity.ok(repo.findAll());
	}

	// GET by id (200)
	@GetMapping("/{id}")
	public ResponseEntity<Customer> getBy(@PathVariable Long id) {
		return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	// POST (201)
	@PostMapping
	public ResponseEntity<Customer> create(@RequestBody Customer customer) {
		customer.setId(null);
		Customer saved = repo.save(customer);

		return ResponseEntity.created(URI.create("/customers/" + saved.getId())).body(saved);
	}

	// PUT (200 or 404 if it doesn't exist in the DB)
	@PutMapping("/{id}")
	public ResponseEntity<Customer> update(@PathVariable Long id, @RequestBody Customer customer) {
		if (!repo.existsById(id)) {
			return ResponseEntity.notFound().build();
		}

		customer.setId(id);
		return ResponseEntity.ok(repo.save(customer));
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
