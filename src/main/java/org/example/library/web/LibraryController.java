package org.example.library.web;

import org.example.library.service.AuthorService;
import org.example.library.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LibraryController {

    private final AuthorService authorService;
    private final BookService bookService;

    public LibraryController(AuthorService authorService, BookService bookService) {
        this.authorService = authorService;
        this.bookService = bookService;
    }

    @GetMapping("/authors")
    public String authors(Model model) {
        model.addAttribute("authors", authorService.list());
        return "authors";
    }

    @PostMapping("/authors")
    public String addAuthor(@RequestParam String name,
                            @RequestParam(required = false) String email) {
        authorService.create(name, email);
        return "redirect:/authors";
    }

    @PostMapping("/authors/{id}/delete")
    public String deleteAuthor(@PathVariable long id) {
        authorService.delete(id);
        return "redirect:/authors";
    }

    @GetMapping("/books")
    public String books(Model model) {
        model.addAttribute("books", bookService.list());
        model.addAttribute("authors", authorService.list());
        return "books";
    }

    @PostMapping("/books")
    public String addBook(@RequestParam long authorId,
                          @RequestParam String title,
                          @RequestParam(required = false) String isbn,
                          @RequestParam(required = false) Integer year) {
        bookService.create(authorId, title, isbn, year);
        return "redirect:/books";
    }

    @PostMapping("/books/{id}/delete")
    public String deleteBook(@PathVariable long id) {
        bookService.delete(id);
        return "redirect:/books";
    }
}
