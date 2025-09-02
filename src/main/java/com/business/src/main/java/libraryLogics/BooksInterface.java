package com.business.src.main.java.libraryLogics;

import com.business.src.main.java.classBase.Library;

public interface BooksInterface {
    int findIndexBook(Library library, String title);

    int findIndexBook(Library library, String title, String author);

    int findIndexBook(Library library, String title, String author, int publicationYear);

    int findIndexBook(Library library, String title, String author, int publicationYear, String isbn);
    int findIndexBook(Library library, String title, String author, String isbn);
}
