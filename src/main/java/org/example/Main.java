package org.example;

public class Main {

    public static void main(String[] args) {

        book book =
                new book(
                        "Spring Boot Guide",
                        "Craig Walls",
                        499
                );

        BookDAO dao = new BookDAO();

        dao.addBook(book);
        dao.viewAllBooks();
        dao.SearchBook("Effective Java");
    }
}