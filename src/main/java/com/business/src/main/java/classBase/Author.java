package com.business.src.main.java.classBase;

import com.business.src.main.java.classBase.Book;

import java.util.ArrayList;
import java.util.List;

public class Author {
    private String name;
    private String lastName;
    private String biography;
    private List<com.business.src.main.java.classBase.Book> books=new ArrayList<>();
    public Author(String name, String lastName, String biography) {
        this.name = name;
        this.lastName = lastName;
        this.biography = biography;
    }
    public void addBook(com.business.src.main.java.classBase.Book book) {
        books.add(book);
    }
    public List<com.business.src.main.java.classBase.Book> getBooks() {
        return books;
    }
    public void setBooks(List<Book> books) {
        this.books = books;
    }
    @Override
    public String toString() {
        return "Author nombre: " + name + ", apellido: " + lastName + ", biografia: " + biography + "]";
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public String getBiography() {
        return biography;
    }
    public void setBiography(String biography) {
        this.biography = biography;
    }
    public Object getAuthor() {
        return this;
    }
}
