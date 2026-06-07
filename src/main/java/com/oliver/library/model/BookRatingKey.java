package com.oliver.library.model;

public record BookRatingKey(double rating, Long id) implements Comparable<BookRatingKey> {

    //record? — Java record je skrátený spôsob zápisu triedy ktorá len drží dáta. Automaticky generuje equals, hashCode, toString a gettery. Ideálne pre kľúče.
    @Override
    public int compareTo(BookRatingKey other) {
        int cmp = Double.compare(this.rating, other.rating);
        if (cmp != 0) return cmp;
        return Long.compare(this.id, other.id);
    }
}