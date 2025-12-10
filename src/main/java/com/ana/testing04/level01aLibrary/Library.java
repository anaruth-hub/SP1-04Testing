package com.ana.testing04.level01aLibrary;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Library {

    private final List<String> books;

    public Library() {
       this.books = new ArrayList<>();

    }
    public  List<String> getBooks() {
        return new ArrayList<>(books);

    }
    public void addBook(String title) {
        validateTitle(title);
        ensureNotDuplicated(title);
        books.add(title);
    }

    public void addBook(String title, int index) {
        validateTitle(title);
        ensureNotDuplicated(title);
        books.add(index, title);

    }

    public String getBookAt(int index) {
        return  books.get(index);
    }

    public  boolean removeBook(String title) {
        validateTitle(title);
        return  books.remove(title);
    }

    public List<String> getBooksStructured() {
        List<String> structured = new ArrayList<>(books);
        Collections.sort(structured);
        return structured;
    }

    private void validateTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("The title cannot be blank or void.");
        }
    }

    private void ensureNotDuplicated(String title) {
        if (books.contains(title)) {
            throw new IllegalArgumentException("The book already exists: " + title);
        }
    }
}


