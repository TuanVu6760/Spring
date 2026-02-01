package com.example.Bai2.service;
import com.example.Bai2.model.Book;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import com.example.Bai2.model.Book;
import java.util.Optional;

@Service
public class BookService {

    private List<Book> books = new ArrayList<>(List.of(
            new Book(1, "Lập trình Java", "Tác giả A"),
            new Book(2, "Spring Boot Cơ Bản", "Tác giả B"),
            new Book(3, "Microservices với Java", "Tác giả C")
    ));
    // 1. Lấy tất cả sách
    public List<Book> getAllBooks() {
        return books;
    }

    // 2. Lấy sách theo ID
    public Book getBookById(int id) {
        return books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // 3. Thêm sách mới
    public void addBook(Book book) {
        books.add(book);
    }

    // 4. Cập nhật sách
    public void updateBook(int id, Book updatedBook) {
        books.stream()
                .filter(book -> book.getId() == id) // Đã sửa từ = thành ==
                .findFirst()
                .ifPresent(book -> {
                    book.setTitle(updatedBook.getTitle());
                    book.setAuthor(updatedBook.getAuthor());
                });
    }

    // 5. Xóa sách
    public void deleteBook(int id) {
        books.removeIf(book -> book.getId() == id); // Đã sửa từ = thành ==
    }
}