package com.oliver.library.controller;


import com.oliver.library.tree.AvlTree;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController //hovorí Springu "táto trieda obsluhuje HTTP requesty a vracia JSON"
@RequestMapping("/api/books") //všetky metódy v tejto triede budú na tejto URL
public class BookController {

    @GetMapping //táto metóda reaguje na GET /api/books
    public List<Integer> testAvl() {
        AvlTree<Integer> tree = new AvlTree<>();
        tree.insert(5);
        tree.insert(3);
        tree.insert(7);
        tree.insert(1);
        tree.insert(4);
        return tree.inOrderTraversal(); // očakávaný výstup: [1, 3, 4, 5, 7]
    }
}
