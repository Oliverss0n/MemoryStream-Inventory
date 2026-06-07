package com.oliver.library.exception;

public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(Long id) {
        super("Kniha s id " + id + " neexistuje");
    }
}