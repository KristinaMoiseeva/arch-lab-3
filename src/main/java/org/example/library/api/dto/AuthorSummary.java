package org.example.library.api.dto;

public class AuthorSummary {
    public Long id;
    public String name;
    public String email;

    public AuthorSummary() {}
    public AuthorSummary(Long id, String name, String email) {
        this.id = id; this.name = name; this.email = email;
    }
}
