package com.weirubj.store;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import com.weirubj.store.model.Customer;
import com.weirubj.store.repository.CustomerRepository;

import tools.jackson.databind.ObjectMapper;

@SpringBootTest
class CustomerControllerTest {
	@Autowired
	private CustomerRepository repo;
	
	@Autowired
	private WebApplicationContext context;
	
	private MockMvc mvc;
	private final ObjectMapper mapper = new ObjectMapper();
	
	@BeforeEach
	void setup() {
		mvc = MockMvcBuilders.webAppContextSetup(context).build();
		repo.deleteAll(); // Clear before the test REMOVE BEFORE MAKING DB
	}
	
	// Create a test customer
	private Customer testCustomer() {
		Customer customer = new Customer();
		customer.setFirstName("Kyle");
		customer.setLastName("Chandler");
		customer.setEmail("kyle-chandler@gmail.com");
		customer.setPhone("(716) 482-9351");
		customer.setCity("Buffalo");
		
		return customer;
	}
	
	// Helper function, used to write the "body" for the "requests"
	private String toJson(Customer customer) throws Exception {
		return mapper.writeValueAsString(customer);
	}
	
	// Create and adds a test customer to the DB
	private String createSampleCustomer() throws Exception {
		return mvc.perform(post("/customers").contentType(MediaType.APPLICATION_JSON).content(toJson(testCustomer())))
				.andExpect(status().isCreated())
				.andReturn().getResponse().getHeader("Location");
	}
	
	// GET
	@Test
	void getAllReturns200AndEmptyListHasNoCustomers() throws Exception {
		mvc.perform(get("/customers"))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$", hasSize(0)));
	}
	
	@Test
	void getAllReturnsEveryCustomer() throws Exception {
		createSampleCustomer();
		createSampleCustomer();
		
		mvc.perform(get("/customers"))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$", hasSize(2)));
	}
	
	@Test
	void getByIdReturns200() throws Exception {
		String url = createSampleCustomer();
		
		mvc.perform(get(url))
		.andExpect(status().isOk());
	}
	
	@Test
	void getCustomerNotInDBReturns404() throws Exception {
		mvc.perform(get("/customers/3"))
		.andExpect(status().isNotFound());
	}
	
	// POST
	@Test
	void postReturns201AndDataIsCorrect() throws Exception {
		String url = createSampleCustomer();
		
		mvc.perform(get(url))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$.firstName").value("Kyle"))
		.andExpect(jsonPath("$.lastName").value("Chandler"))
		.andExpect(jsonPath("$.city").value("Buffalo"));
	}
	
	// PUT
	@Test
	void putReturns200AndChangesAreSavedInDB() throws Exception {
		String url = createSampleCustomer();
		
		Customer changed = testCustomer();
		changed.setFirstName("Rick");
		changed.setLastName("James");
		
		mvc.perform(put(url).contentType(MediaType.APPLICATION_JSON).content(toJson(changed)))
		.andExpect(status().isOk());
		
		mvc.perform(get(url))
		.andExpect(jsonPath("$.firstName").value("Rick"))
		.andExpect(jsonPath("$.lastName").value("James"));
	}
	
	@Test
	void putCustomerNotInDBReturns404() throws Exception {
		mvc.perform(put("/customers/20").contentType(MediaType.APPLICATION_JSON).content(toJson(testCustomer())))
		.andExpect(status().isNotFound());
	}
	
	// DELETE
	@Test
	void deleteReturns204AndThenTryToGetDeletedCustomerReturns404() throws Exception {
		String url = createSampleCustomer();
		
		mvc.perform(delete(url)).andExpect(status().isNoContent());
		mvc.perform(get(url)).andExpect(status().isNotFound());
	}
	
	@Test
	void deleteCustomerNotInDBReturns404() throws Exception {
		mvc.perform(delete("/customers/20")).andExpect(status().isNotFound());
	}
}