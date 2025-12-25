package org.example.library.service;

import org.example.library.model.Book;
import org.example.library.repo.AuthorRepository;
import org.example.library.repo.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookService {
    private final BookRepository books;
    private final AuthorRepository authors;

    public BookService(BookRepository books, AuthorRepository authors) {
        this.books = books;
        this.authors = authors;
    }

    @Transactional
    public Book create(long authorId, String title, String isbn, Integer year) {
        var author = authors.findById(authorId).orElse(null);
        if (author == null) return null;

        var b = new Book(author, title.trim(),
                (isbn == null || isbn.isBlank()) ? null : isbn.trim(),
                year);
        return books.save(b);
    }

    @Transactional(readOnly = true)
    public List<Book> list() {
        return books.findAll();
    }

    @Transactional
    public boolean delete(long id) {
        if (!books.existsById(id)) return false;
        books.deleteById(id);
        return true;
    }
}
