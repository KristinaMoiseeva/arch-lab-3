package org.example.library.api;

import org.example.library.api.dto.*;
import org.example.library.api.xml.XmlStylesheetRenderer;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class LibraryRestController {

    private final LibraryApiService api;
    private final XmlStylesheetRenderer xml;

    public LibraryRestController(LibraryApiService api, XmlStylesheetRenderer xml) {
        this.api = api;
        this.xml = xml;
    }

    // -------- AUTHORS --------

    @GetMapping(value = "/authors", produces = MediaType.APPLICATION_JSON_VALUE)
    public AuthorsDocument authorsJson() {
        return api.listAuthors();
    }

    @GetMapping(value = "/authors", produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> authorsXml() {
        return xml.ok(api.listAuthors(), "/xsl/authors.xsl");
    }

    @GetMapping(value = "/authors/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<AuthorDocument> authorJson(@PathVariable long id) {
        var doc = api.getAuthor(id);
        return doc == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(doc);
    }

    @GetMapping(value = "/authors/{id}", produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> authorXml(@PathVariable long id) {
        var doc = api.getAuthor(id);
        return doc == null ? ResponseEntity.notFound().build() : xml.ok(doc, "/xsl/author.xsl");
    }

    public static class AuthorUpsertRequest {
        public String name;
        public String email;
        public AuthorUpsertRequest() {}
    }

    @PostMapping(
            value = "/authors",
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE},
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<AuthorDocument> createAuthorJson(@RequestBody AuthorUpsertRequest req) {
        if (req == null || req.name == null || req.name.isBlank()) return ResponseEntity.badRequest().build();
        return ResponseEntity.status(201).body(api.createAuthor(req.name, req.email));
    }

    @PostMapping(
            value = "/authors",
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE},
            produces = MediaType.APPLICATION_XML_VALUE
    )
    public ResponseEntity<String> createAuthorXml(@RequestBody AuthorUpsertRequest req) {
        if (req == null || req.name == null || req.name.isBlank()) return ResponseEntity.badRequest().build();
        var doc = api.createAuthor(req.name, req.email);
        return ResponseEntity.status(201).contentType(MediaType.APPLICATION_XML)
                .body(xml.ok(doc, "/xsl/author.xsl").getBody());
    }

    @DeleteMapping("/authors/{id}")
    public ResponseEntity<Void> deleteAuthor(@PathVariable long id) {
        return api.deleteAuthor(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    // -------- BOOKS --------

    @GetMapping(value = "/books", produces = MediaType.APPLICATION_JSON_VALUE)
    public BooksDocument booksJson() {
        return api.listBooks();
    }

    @GetMapping(value = "/books", produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> booksXml() {
        return xml.ok(api.listBooks(), "/xsl/books.xsl");
    }

    @GetMapping(value = "/books/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<BookDocument> bookJson(@PathVariable long id) {
        var doc = api.getBook(id);
        return doc == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(doc);
    }

    @GetMapping(value = "/books/{id}", produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> bookXml(@PathVariable long id) {
        var doc = api.getBook(id);
        return doc == null ? ResponseEntity.notFound().build() : xml.ok(doc, "/xsl/book.xsl");
    }

    public static class BookCreateRequest {
        public Long authorId;
        public String title;
        public String isbn;
        public Integer publishedYear;
        public BookCreateRequest() {}
    }

    @PostMapping(
            value = "/books",
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE},
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<BookDocument> createBookJson(@RequestBody BookCreateRequest req) {
        if (req == null || req.authorId == null || req.title == null || req.title.isBlank())
            return ResponseEntity.badRequest().build();

        var doc = api.createBook(req.authorId, req.title, req.isbn, req.publishedYear);
        return doc == null ? ResponseEntity.badRequest().build() : ResponseEntity.status(201).body(doc);
    }

    @PostMapping(
            value = "/books",
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE},
            produces = MediaType.APPLICATION_XML_VALUE
    )
    public ResponseEntity<String> createBookXml(@RequestBody BookCreateRequest req) {
        if (req == null || req.authorId == null || req.title == null || req.title.isBlank())
            return ResponseEntity.badRequest().build();

        var doc = api.createBook(req.authorId, req.title, req.isbn, req.publishedYear);
        return doc == null ? ResponseEntity.badRequest().build()
                : ResponseEntity.status(201).contentType(MediaType.APPLICATION_XML)
                .body(xml.ok(doc, "/xsl/book.xsl").getBody());
    }

    @DeleteMapping("/books/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable long id) {
        return api.deleteBook(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
