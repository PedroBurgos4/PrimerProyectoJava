package com.application;

import com.classBase.Author;
import com.classBase.Book;
import com.classBase.Library;
import com.classBase.User;
import com.libraryLogics.LogicsAuthor;

import static com.libraryLogics.LogicsAuthor.deleteAuthor;
import static com.libraryLogics.LogicsAuthor.updateAuthor;


public class App {
    public static void main(String[] args) {
        //Creando la libreria
        Library library = new Library();
        //creando libros
        Book book1 = new Book("El principito",  "Antoine de Saint-Exupéry",1943,"1234567890");
        System.out.println(book1);
        Book book2 = new Book("El Quijote",  " Miguel de Cervantes",1605,"0987654321");
        System.out.println(book2);
        //agregando libros a la libreria
        library.addBook(book1);
        library.addBook(book2);
        System.out.println(library.getBooks());
        //creando autores
        Author author1 = new Author("Antoine ", "de Saint-Exupéry","Antoine Marie Jean-Baptiste Roger, conde de Saint-Exupéry, conocido como Antoine de Saint-Exupéry, fue un aviador y escritor francés, autor de la famosa obra El principito.");
        System.out.println(author1);
        Author author2 = new Author("Miguel ", "de Cervantes","Miguel de Cervantes Saavedra, conocido como Miguel de Cervantes, fue un escritor español, autor de la famosa obra El Quijote.");
        System.out.println(author2);
        Author author3 = new Author("Miguel ", "de Cervantes","Miguel de Cervantes Saavedra, conocido como Miguel de Cervantes, fue un escritor español, autor de la famosa obra El Quijote.");
        System.out.println(author3);
        Author author4 = new Author("Stephen ", "King","Stephen Edwin King, también conocido por su pseudónimo Richard Bachman, es un escritor estadounidense de novelas de terror, ficción sobrenatural, misterio, ciencia ficción y literatura fantástica. Sus libros han vendido más de 500 millones de ejemplares, y en su mayoría han sido adaptados al cine y a la televisión.");
        System.out.println(author3);
        //agregando autores a la libreria
        LogicsAuthor.addAuthor(library, author1);
        LogicsAuthor.addAuthor(library, author2);
        LogicsAuthor.addAuthor(library, author3);
        LogicsAuthor.addAuthor(library, author4);

        //creando usuarios
        User user1 = new User("Juan", "juanperez@gmail.com", "12345678");
        System.out.println(user1);
        User user2 = new User("Maria", "mgarcia@hotmail.com", "87654321");
        System.out.println(user2);
        //agregando usuarios a la libreria
        library.addUser(user1);
        library.addUser(user2);
        System.out.println(library.getUsers());
        //Actualizando autores
        System.out.println("----Actualizacion de autores------");
        updateAuthor(library, "Antoine ", "name","Antoine de Saint-Exupéry");
        updateAuthor(library, "Miguel ", "lastName","de Cervantess");
        updateAuthor(library, "Miguel ", "biography","Miguel de Cervantes Saavedra, conocido como Miguel de Cervantes, fue un escritor español, autor de la más famosa obra El Quijote.");
        //Eliminando autores
        System.out.println("----Eliminacion de autores------");
        LogicsAuthor.deleteAuthor(library, "Antoine ");
        LogicsAuthor.deleteAuthor(library, "Miguel ");
        LogicsAuthor.deleteAuthor(library, "Antoine de Saint-Exupéry");

    }
}
