package com.business.src.main.java.classBase;

public class Book {
    private String title;
    private String author;
    private int publicationYear;
    private String isbn;

    public Book(String title, String author, int publicationYear, String isbn) {
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.isbn = isbn;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    public int getPublicationYear() {
        return publicationYear;
    }
    public String getIsbn() {
        return isbn;
    }
    @Override
    public String toString() {
        return "Libro Titulo: " + title + ", autor: " + author + ", año de publicacion: " + publicationYear + ", isbn: " + isbn + " ";
    }
    public Object getBook() {
        return this;
    }

}
