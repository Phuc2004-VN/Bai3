package com.example.demo2.Service;

import com.example.demo2.Model.Book;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private List<Book> books = new ArrayList<>();
    private int nextId = 1;
    // private List<Book> books = new ArrayList<>(List.of(
    //         new Book(1, "Ngành bạn mong muốn", "Hà Minh Tuấn"),
    //         new Book(2, "Công nghệ thông tin", "Nguyễn Văn Tuất"),
    //         new Book(3, "Lập trình Java", "Trần Thị Lạ"),
    //         new Book(4, "Phát triển web", "Lê Văn Bầu")
    // ));

    public List<Book> getAllBooks() {
        return books;
    }

    public Book getBookById(int id) {
        return books.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void addBook(Book book) {
        book.setId(nextId++);
        books.add(book);
    }

    public void updateBook(int id, Book bookDetails) {
        Optional<Book> bookExist = books.stream()
                .filter(b -> b.getId() == id)
                .findFirst();
        
        if (bookExist.isPresent()) {
            Book b = bookExist.get();
            b.setTitle(bookDetails.getTitle());
            b.setAuthor(bookDetails.getAuthor());
        }
    }

    public void deleteBook(int id) {
        books.removeIf(b -> b.getId() == id);
    }
}