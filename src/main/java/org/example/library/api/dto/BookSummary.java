package org.example.library.api.dto;

public class BookSummary {
    public Long id;
    public Long authorId;
    public String title;
    public String isbn;
    public Integer publishedYear;

    public BookSummary() {}
    public BookSummary(Long id, Long authorId, String title, String isbn, Integer publishedYear) {
        this.id = id; this.authorId = authorId; this.title = title; this.isbn = isbn; this.publishedYear = publishedYear;
    }
}
