package org.example.library.api.dto;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import java.util.List;

@JacksonXmlRootElement(localName = "author")
public class AuthorDocument {
    public Long id;
    public String name;
    public String email;

    @JacksonXmlElementWrapper(localName = "books")
    @JacksonXmlProperty(localName = "book")
    public List<BookSummary> books;

    public AuthorDocument() {}
    public AuthorDocument(Long id, String name, String email, List<BookSummary> books) {
        this.id = id; this.name = name; this.email = email; this.books = books;
    }
}
