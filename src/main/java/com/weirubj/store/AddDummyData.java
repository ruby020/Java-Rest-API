package com.weirubj.store;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.weirubj.store.model.Book;
import com.weirubj.store.model.Customer;
import com.weirubj.store.repository.BookRepository;
import com.weirubj.store.repository.CustomerRepository;

@Component
public class AddDummyData implements CommandLineRunner {
	private final BookRepository books;
	private final CustomerRepository customers;

	public AddDummyData(BookRepository books, CustomerRepository customers) {
		this.books = books;
		this.customers = customers;
	}

	@Override
	public void run(String... args) {
		
		// Adding two books and two customers to the DB for testing
		/*if (books.count() == 0) {
			books.saveAll(List.of(book("Of Mice and Men", "John Steinbeck", 1937, 19.99, 10),
					book("East of Eden", "John Steinbeck", 1952, 24.99, 5)));
		}

		if (customers.count() == 0) {
			customers.saveAll(List.of(customer("Aaron", "Pierre", "aaron-pierre@gmail.com", "20 7734 8220", "London"),
					customer("Mads", "Mikkelsen", "mads-mikkelsen@gmail.com", "29 88 59 33", "Copenhagen")));
		}*/
	}

	// Helper function
	private Book book(String title, String author, int year, BigDecimal price, int stock) {
		Book book = new Book(title, author, year, price, stock);

		book.setTitle(title);
		book.setAuthor(author);
		book.setPublicationYear(year);
		book.setPrice(price);
		book.setStock(stock);

		return book;
	}

	private Customer customer(String first, String last, String email, String phone, String city) {
		Customer customer = new Customer();

		customer.setFirstName(first);
		customer.setLastName(last);
		customer.setEmail(email);
		customer.setPhone(phone);
		customer.setCity(city);

		return customer;
	}

}
