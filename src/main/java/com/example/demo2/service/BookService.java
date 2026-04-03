package com.example.demo2.service;
import com.example.demo2.model.Book;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
@Service
public class BookService {
    private final List<Book> books = new ArrayList<>();
    public BookService() {
        books.add(new Book(1, "Lap trinh Java", "Nguyen Van A"));
        books.add(new Book(2, "Spring Boot co ban", "Tran Thi B"));
        books.add(new Book(3, "Thymeleaf thuc hanh", "Le Van C"));
    }

    public List<Book> getAllBooks() {
        return books;
    }
    public Book getBookById(Integer id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
    public void addBook(Book book) {
        if (book.getId() == null) {
            int newId = books.isEmpty() ? 1 : books.get(books.size() - 1).getId() + 1;
            book.setId(newId);
        }
        books.add(book);
    }
    public void updateBook(Book updatedBook) {
        Book existingBook = getBookById(updatedBook.getId());
        if (existingBook != null) {
            existingBook.setTitle(updatedBook.getTitle());
            existingBook.setAuthor(updatedBook.getAuthor());
        }
    }

    public void deleteBook(Integer id) {
        books.removeIf(book -> book.getId().equals(id));
    }
}
