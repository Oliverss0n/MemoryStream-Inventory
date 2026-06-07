package com.oliver.library.repository;

import com.oliver.library.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
}

//stačí extends JpaRepository a Spring ti automaticky vygeneruje implementáciu s týmito metódami (bez toho aby si napísal jediný SQL)
