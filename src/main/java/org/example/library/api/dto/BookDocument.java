package org.example.library.api.dto;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

@JacksonXmlRootElement(localName = "book")
public class BookDocument {
    public Long id;
    public Long authorId;
    public String title;
    public String isbn;
    public Integer publishedYear;

    public AuthorSummary author; // для навигации на автора

    public BookDocument() {}
    public BookDocument(Long id, Long authorId, String title, String isbn, Integer publishedYear, AuthorSummary author) {
        this.id = id; this.authorId = authorId; this.title = title; this.isbn = isbn; this.publishedYear = publishedYear;
        this.author = author;
    }
}
