# A small REST API in Java

## List of criteria

- [X] Book model
- [X] Customer model
- [X] Endpoint for both Book and Customer models
- [X] Endpoints has functioning CRUD (Create, Read, Update, Delete) operations
  - [X] Get all
  - [X] Get by ID
  - [X] Post new object
  - [X] Update existing object
  - [X] Delete existing object
  - [X] Return correct responses
  - [X] Handle 200 for Reads and Updates, 201 for Creates, 204 for Deletes and 404 for missing IDs

## Technology used

Used the [spring.io setup project](https://start.spring.io/).
For the setup I used the Spring Framework for Java 21. Maven. Packaging Jar. Configuration: Properties.

With a few dependencies:

- Spring Web (It's needed according to their website)
- H2 Database (It's an SQL database that's in memory. The description sounded right for this setup.)
- Spring Data JPA (For when I'll move from the in memory DB to an actual DB)

## How to run

I used Eclipse.
Just import it with File->Import->Maven->Existing Maven Projects and then just import it using the pom.xml.

And now just run **StoreApplication.java** to run the API.

I've also written some Unit Tests. Initially to test the CRUD operations, but you can run all of them by running **BookControllerTest.java** or **CustomerControllerTest.java** under src/test/java

![Unit Test](./res/UTest.png)

![Unit Test](./res/UTest2.png)

### Working Endpoints

- <http://localhost:8080/books>
- <http://localhost:8080/books/IdOfBookInDB>
- <http://localhost:8080/customers>
- <http://localhost:8080/customers/IdOfCustomerInDB>
