package com.oliver.library.service;


import com.oliver.library.exception.BookNotFoundException;
import com.oliver.library.model.Book;
import com.oliver.library.model.BookRatingKey;
import com.oliver.library.repository.BookRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service //označuje biznis vrstvu. Controller volá Service, Service volá Repository. Nikdy Controller → Repository priamo.
public class BookService {
    private final BookRepository bookRepository;

    private final BookIndexService bookIndexService;

    public BookService(BookRepository bookRepository, BookIndexService bookIndexService) {
        this.bookIndexService = bookIndexService;
        this.bookRepository = bookRepository;
    }

    @PostConstruct
    // táto metóda sa zavolá automaticky po tom čo Spring vytvorí bean. Ideálne miesto na inicializáciu indexu z DB.
    public void initIndex() {
        List<Book> allBooks = bookRepository.findAll();
        for (Book book : allBooks) {
            bookIndexService.addToIndex(book);
        }
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book addBook(Book book) {
        Book saved = bookRepository.save(book);
        bookIndexService.addToIndex(saved);
        bookIndexService.printIndex();  // dočasný debug
        return saved;
    }

    public List<Book> findByRatingRange(double min, double max) {
        if (min < 0 || max > 10 || min > max) {
            throw new IllegalArgumentException("Rating musí byť v rozsahu 0-10 a min musí byť menší ako max");
        }
        List<BookRatingKey> keys = bookIndexService.findByRatingRange(min, max);
        return keys.stream()
                .map(key -> bookRepository.findById(key.id()).orElseThrow())
                .toList();
    }

    public List<Book> addBooks(List<Book> books) {
        List<Book> saved = bookRepository.saveAll(books);
        saved.forEach(bookIndexService::addToIndex);
        bookIndexService.printIndex();
        return saved;
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
    }


}
