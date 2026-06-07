package com.oliver.library.controller;


import com.oliver.library.model.Book;
import com.oliver.library.service.BookService;
import com.oliver.library.tree.AvlTree;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //hovorí Springu "táto trieda obsluhuje HTTP requesty a vracia JSON"
@RequestMapping("/api/books") //všetky metódy v tejto triede budú na tejto URL
public class BookController {


    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }


    @GetMapping //get
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @PostMapping //reaguje na POST /api/books
    public Book addBook(@RequestBody Book book) { //@RequestBody — Spring automaticky deserializuje JSON z requestu na objekt Book
        return bookService.addBook(book);
    }

    @GetMapping("/search")
    public List<Book> searchByRating(@RequestParam double min, @RequestParam double max) {
        return bookService.findByRatingRange(min, max);
    }

    @PostMapping("/batch")
    public List<Book> addBooks(@RequestBody List<Book> books) {
        return bookService.addBooks(books);
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        return bookService.getBookById(id);
    }

}
