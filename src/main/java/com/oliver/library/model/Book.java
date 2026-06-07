package com.oliver.library.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity //hovorí JPA "táto trieda = tabuľka v DB". Spring automaticky vytvorí tabuľku
@Table(name = "books")
@Data // (Lombok) — automaticky vygeneruje getters, setters, toString, equals — nemusíš písať nič
@NoArgsConstructor
@AllArgsConstructor//Lombok vygeneruje konštruktory

public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //primárny kľúč, auto-increment
    private Long id;
    private String title;
    private String author;
    @Column(name = "published_year")
    private int year;
    private double rating;

}
