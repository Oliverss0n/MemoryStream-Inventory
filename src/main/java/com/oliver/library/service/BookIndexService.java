package com.oliver.library.service;

import com.oliver.library.model.Book;
import com.oliver.library.model.BookRatingKey;
import com.oliver.library.tree.AvlTree;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookIndexService {
    private final AvlTree<BookRatingKey> ratingIndex = new AvlTree<>();

    public void addToIndex(Book book) {
        ratingIndex.insert(new BookRatingKey(book.getRating(), book.getId()));
    }

    public void removeFromIndex(Book book) {
        ratingIndex.delete(new BookRatingKey(book.getRating(), book.getId()));
    }

    public List<BookRatingKey> findByRatingRange(double min, double max) {
        return ratingIndex.findInterval(
                new BookRatingKey(min, Long.MIN_VALUE),
                new BookRatingKey(max, Long.MAX_VALUE)
        );
    }

    public void printIndex() {
        System.out.println("Index (inorder): " + ratingIndex.inOrderTraversal());
    }

}
