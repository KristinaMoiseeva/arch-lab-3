package org.example.library.repo;

import org.example.library.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByAuthorIdOrderById(Long authorId);

    @Query("select b from Book b join fetch b.author where b.id = ?1")
    Optional<Book> findByIdWithAuthor(Long id);
}
