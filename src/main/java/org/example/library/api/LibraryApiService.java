package org.example.library.api;

import org.example.library.api.dto.*;
import org.example.library.model.Author;
import org.example.library.model.Book;
import org.example.library.repo.AuthorRepository;
import org.example.library.repo.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LibraryApiService {

    private final AuthorRepository authors;
    private final BookRepository books;

    public LibraryApiService(AuthorRepository authors, BookRepository books) {
        this.authors = authors;
        this.books = books;
    }

    @Transactional(readOnly = true)
    public AuthorsDocument listAuthors() {
        List<AuthorSummary> items = authors.findAll().stream()
                .sorted((a,b) -> Long.compare(a.getId(), b.getId()))
                .map(a -> new AuthorSummary(a.getId(), a.getName(), a.getEmail()))
                .toList();
        return new AuthorsDocument(items);
    }

    @Transactional(readOnly = true)
    public AuthorDocument getAuthor(long id) {
        Author a = authors.findById(id).orElse(null);
        if (a == null) return null;

        List<BookSummary> b = books.findByAuthorIdOrderById(a.getId()).stream()
                .map(x -> new BookSummary(x.getId(), a.getId(), x.getTitle(), x.getIsbn(), x.getPublishedYear()))
                .toList();

        return new AuthorDocument(a.getId(), a.getName(), a.getEmail(), b);
    }

    @Transactional
    public AuthorDocument createAuthor(String name, String email) {
        Author a = new Author(name.trim(), (email == null || email.isBlank()) ? null : email.trim());
        a = authors.save(a);
        return new AuthorDocument(a.getId(), a.getName(), a.getEmail(), List.of());
    }

    @Transactional(readOnly = true)
    public BooksDocument listBooks() {
        List<BookSummary> items = books.findAll().stream()
                .sorted((a,b) -> Long.compare(a.getId(), b.getId()))
                .map(b -> new BookSummary(b.getId(), b.getAuthor().getId(), b.getTitle(), b.getIsbn(), b.getPublishedYear()))
                .toList();
        return new BooksDocument(items);
    }

    @Transactional(readOnly = true)
    public BookDocument getBook(long id) {
        Book b = books.findByIdWithAuthor(id).orElse(null);
        if (b == null) return null;

        var a = b.getAuthor();
        var authorSummary = new AuthorSummary(a.getId(), a.getName(), a.getEmail());

        return new BookDocument(b.getId(), a.getId(), b.getTitle(), b.getIsbn(), b.getPublishedYear(), authorSummary);
    }

    @Transactional
    public BookDocument createBook(long authorId, String title, String isbn, Integer year) {
        Author a = authors.findById(authorId).orElse(null);
        if (a == null) return null;

        Book b = new Book(a, title.trim(),
                (isbn == null || isbn.isBlank()) ? null : isbn.trim(),
                year);
        b = books.save(b);

        return new BookDocument(b.getId(), a.getId(), b.getTitle(), b.getIsbn(), b.getPublishedYear(),
                new AuthorSummary(a.getId(), a.getName(), a.getEmail()));
    }

    @Transactional
    public boolean deleteAuthor(long id) {
        if (!authors.existsById(id)) return false;
        authors.deleteById(id);
        return true;
    }

    @Transactional
    public boolean deleteBook(long id) {
        if (!books.existsById(id)) return false;
        books.deleteById(id);
        return true;
    }
}
