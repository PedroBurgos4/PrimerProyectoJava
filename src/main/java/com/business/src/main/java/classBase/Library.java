package com.business.src.main.java.classBase;
import com.business.src.main.java.classBase.Author;
import com.business.src.main.java.classBase.Book;
import com.business.src.main.java.classBase.User;



import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<com.business.src.main.java.classBase.Book> books=new ArrayList<>();
    private List<com.business.src.main.java.classBase.User> users=new ArrayList<>();
    private List<com.business.src.main.java.classBase.Author> authors=new ArrayList<>();


    public List<com.business.src.main.java.classBase.Book> getBooks() {
        return books;
    }

    public void setBooks(List<com.business.src.main.java.classBase.Book> books) {
        this.books = books;
    }

    public List<com.business.src.main.java.classBase.User> getUsers() {
        return users;
    }

    public void setUsers(List<com.business.src.main.java.classBase.User> users) {
        this.users = users;
    }

    public List<com.business.src.main.java.classBase.Author> getAuthors() {
        return authors;
    }

    public void setAuthors(List<com.business.src.main.java.classBase.Author> authors) {
        this.authors = authors;
    }

    public void addBook(com.business.src.main.java.classBase.Book book) {
        books.add(book);
    }

    public void addUser(com.business.src.main.java.classBase.User user) {
        users.add(user);
    }

    public void addAuthor(com.business.src.main.java.classBase.Author author) {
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
