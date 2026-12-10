package com.weirubj.store;

import static org.hamcrest.Matchers.*; // https://stackoverflow.com/questions/70354292/how-to-import-willreturn-hassize-and-is-methods-for-a-spring-test

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.math.BigDecimal;
import java.math.BigInteger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import com.weirubj.store.model.Book;
import com.weirubj.store.repository.BookRepository;

import tools.jackson.databind.ObjectMapper;

@SpringBootTest
class BookControllerTest {
	
	@Autowired
	private BookRepository repo;
	
	@Autowired
	private WebApplicationContext context;
	
	private MockMvc mvc;
	private final ObjectMapper mapper = new ObjectMapper();
	
	@BeforeEach
	void setup() {
		mvc = MockMvcBuilders.webAppContextSetup(context).build();
		repo.deleteAll(); // Clear before the test REMOVE BEFORE MAKING DB
	}
	
	// Create a test book
	private Book testBook() {
		Book book = new Book();
		book.setTitle("Of Mice and Men");
		book.setAuthor("John Steinbeck");
		book.setPublicationYear(1937);
		book.setPrice(new BigDecimal("19.99"));
		book.setStock(10);
		
		return book;
	}
	
	// Helper function, used to write the "body" for the "requests"
	private String toJson(Book book) throws Exception {
		return mapper.writeValueAsString(book);
	}
	
	// Create and adds a test book to the DB
	private String createSampleBook() throws Exception {
		return mvc.perform(post("/books").contentType(MediaType.APPLICATION_JSON).content(toJson(testBook())))
				.andExpect(status().isCreated())
				.andReturn().getResponse().getHeader("Location");
	}
	
	// GET
	@Test
	void getAllReturns200AndEmptyListHasNoBooks() throws Exception {
		mvc.perform(get("/books"))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$", hasSize(0)));
	}
	
	@Test
	void getAllReturnsEveryBook() throws Exception {
		createSampleBook();
		createSampleBook();
		
		mvc.perform(get("/books"))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$", hasSize(2)));
	}
	
	@Test
	void getByIdReturns200() throws Exception {
		String url = createSampleBook();
		
		mvc.perform(get(url)).andExpect(status().isOk());
	}
	
	@Test
	void getBookNotInDBReturns404() throws Exception {
		mvc.perform(get("/books/3")).andExpect(status().isNotFound());
	}
	
	// POST
	@Test
	void postReturns201AndDataIsCorrect() throws Exception {
		String url = createSampleBook();
		
		mvc.perform(get(url)).andExpect(status().isOk())
		.andExpect(jsonPath("$.title").value("Of Mice and Men"))
		.andExpect(jsonPath("$.author").value("John Steinbeck"));
	}
	
	// PUT
	@Test
	void putReturns200AndChangesAreSavedInDB() throws Exception {
		String url = createSampleBook();
		
		Book changed = testBook();
		changed.setTitle("East of Eden");
		changed.setPublicationYear(1952);
		
		mvc.perform(put(url).contentType(MediaType.APPLICATION_JSON).content(toJson(changed)))
		.andExpect(status().isOk());
		mvc.perform(get(url)).andExpect(jsonPath("$.title").value("East of Eden"));
	}
	
	@Test
	void putBookNotInDBReturns404() throws Exception {
		mvc.perform(put("/books/20").contentType(MediaType.APPLICATION_JSON).content(toJson(testBook())))
		.andExpect(status().isNotFound());
	}
	
	// DELETE
	@Test
	void deleteReturns204AndThenTryToGetDeletedBookReturns404() throws Exception {
		String url = createSampleBook();
		
		mvc.perform(delete(url)).andExpect(status().isNoContent());
		mvc.perform(get(url)).andExpect(status().isNotFound());
	}
	
	@Test
	void deleteBookNotInDBReturns404() throws Exception {
		mvc.perform(delete("/books/20")).andExpect(status().isNotFound());
	}
}
