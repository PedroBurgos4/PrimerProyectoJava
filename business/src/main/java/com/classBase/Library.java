package com.classBase;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books=new ArrayList<>();
    private List<User> users=new ArrayList<>();
    private List<Author> authors=new ArrayList<>();


    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public List<Author> getAuthors() {
        return authors;
    }

    public void setAuthors(List<Author> authors) {
        this.authors = authors;
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void addAuthor(Author author) {
        authors.add(author);
    }

    public void removeBook(Book book) {
        books.remove(book);
    }

    public void removeUser(User user) {
        users.remove(user);
    }

    public void removeAuthor(Author author) {
        authors.remove(author);
    }

    public Object getLibrary() {
        return this;
    }

    @Override
    public String toString() {
        return "Library [books=" + books + ", users=" + users + ", authors=" + authors + "]";
    }

}
