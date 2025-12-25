package org.example.library.service;

import org.example.library.model.Author;
import org.example.library.repo.AuthorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AuthorService {
    private final AuthorRepository repo;

    public AuthorService(AuthorRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public Author create(String name, String email) {
        var a = new Author(name, (email == null || email.isBlank()) ? null : email.trim());
        return repo.save(a);
    }

    @Transactional(readOnly = true)
    public Author get(long id) {
        return repo.findById(id).orElse(null);
    }

    @Transactional(readOnly = true)
    public List<Author> list() {
        return repo.findAll();
    }

    @Transactional
    public boolean delete(long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}
