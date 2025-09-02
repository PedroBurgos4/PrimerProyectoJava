package com.business.src.main.java.classBase;

import com.business.src.main.java.classBase.Book;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String name;
    private String email;
    private String password;
    private List<com.business.src.main.java.classBase.Book> borrowedBooks=new ArrayList<>();

    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public void addBorrowBook(com.business.src.main.java.classBase.Book book) {
        borrowedBooks.add(book);
    }

    public void removeBorrowBook(com.business.src.main.java.classBase.Book book) {
        borrowedBooks.remove(book);
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "Usuario nombre:" + name + ", correo: " + email + ", contraseña: " + password ;
    }

    public Object getUser() {
        return this;
    }

}
