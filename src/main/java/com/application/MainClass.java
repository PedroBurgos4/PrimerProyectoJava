package com.application;

import com.business.src.main.java.classBase.Author;
import com.business.src.main.java.classBase.Book;
import com.business.src.main.java.classBase.Library;
import com.business.src.main.java.classBase.User;
import com.business.src.main.java.libraryLogics.LogicUser;
import com.business.src.main.java.libraryLogics.LogicsAuthor;
import com.business.src.main.java.libraryLogics.LogicsBooks;

import static com.business.src.main.java.libraryLogics.LogicsAuthor.updateAuthor;


public class MainClass {


    public static void Application() {
        //Creando la libreria
        Library library = new Library();
        //creando libros
        Book book1 = new Book("El principito", "Antoine de Saint-Exupéry", 1943, "1234567890");
        System.out.println(book1);
        Book book2 = new Book("El Quijote", " Miguel de Cervantes", 1605, "0987654321");
        System.out.println(book2);
        Book book3 = new Book("El Quijote", "Miguel de Cervantes", 1607, "09876543241");
        System.out.println(book2);
        Book book4 = new Book("El principito", "Antoine de Saint-Exupéry", 2025, "1234567999");
        System.out.println(book1);

        //agregando libros a la libreria
        System.out.println("----Agregando libros a la libreria------");
        LogicsBooks.addBook(library, book1);
        LogicsBooks.addBook(library, book2);
        LogicsBooks.addBook(library, book1);
        LogicsBooks.addBook(library, null);
        LogicsBooks.addBook(library, book3);
        LogicsBooks.addBook(library, book4);


        //busqueda de libros
        System.out.println("----Busqueda de libros------");
        LogicsBooks.findBook(library, "El principito");
        LogicsBooks.findBook(library, "El Quijote");
        LogicsBooks.findBook(library, "El principito", "Antoine de Saint-Exupéry");
        LogicsBooks.findBook(library, "El principito", "Antoine de Saint-Exupéry", 2025);
        LogicsBooks.findBook(library, "El principito", "Antoine de Saint-Exupéry", 1943, "1234567890");

        //actualizacion de libros
        System.out.println("----Actualizacion de libros------");
        LogicsBooks.updateBook(library, "El principito", "Antoine de Saint-Exupéry", "author", "Antoine de Saint-Exupéryy");
        LogicsBooks.updateBook(library, "El principito", "Antoine de Saint-Exupéry", 1943, "title", "El principito2");

        //eliminacion de libros
        System.out.println("----Eliminacion de libros------");
        LogicsBooks.deleteBook(library, "El principito", "Antoine de Saint-Exupéry", 1943);
        LogicsBooks.deleteBook(library, "El Quijote", "Miguel de Cervantes", "09876543241");
        LogicsBooks.deleteBook(library, "El principito", "Antoine de Saint-Exupéry", 2025);

        System.out.println("-------------------------------------------------------------");

        //creando autores
        System.out.println("----Creando autores------");
        Author author1 = new Author("Antoine ", "de Saint-Exupéry", "Antoine Marie Jean-Baptiste Roger, conde de Saint-Exupéry, conocido como Antoine de Saint-Exupéry, fue un aviador y escritor francés, autor de la famosa obra El principito.");
        System.out.println(author1);
        Author author2 = new Author("Miguel ", "de Cervantes", "Miguel de Cervantes Saavedra, conocido como Miguel de Cervantes, fue un escritor español, autor de la famosa obra El Quijote.");
        System.out.println(author2);
        Author author3 = new Author("Miguel ", "de Cervantes", "Miguel de Cervantes Saavedra, conocido como Miguel de Cervantes, fue un escritor español, autor de la famosa obra El Quijote.");
        System.out.println(author3);
        Author author4 = new Author("Stephen ", "King", "Stephen Edwin King, también conocido por su pseudónimo Richard Bachman, es un escritor estadounidense de novelas de terror, ficción sobrenatural, misterio, ciencia ficción y literatura fantástica. Sus libros han vendido más de 500 millones de ejemplares, y en su mayoría han sido adaptados al cine y a la televisión.");
        System.out.println(author3);

        //agregando autores a la libreria
        System.out.println("----Agregando autores a la libreria------");
        LogicsAuthor.addAuthor(library, author1);
        LogicsAuthor.addAuthor(library, author2);
        LogicsAuthor.addAuthor(library, author3);
        LogicsAuthor.addAuthor(library, author4);

        //Actualizando autores
        System.out.println("----Actualizacion de autores------");
        updateAuthor(library, "Antoine ", "de Saint-Exupéry", "name", "Antoine de Saint-Exupéry");
        updateAuthor(library, "Miguel ", "de Cervantes", "lastName", "de Cervantess");
        updateAuthor(library, "Miguel ", "de Cervantess", "biography", "Miguel de Cervantes Saavedra, conocido como Miguel de Cervantes, fue un escritor español, autor de la más famosa obra El Quijote.");

        //busqueda de autores
        System.out.println("----Busqueda de autores------");
        LogicsAuthor.findAuthor(library, "Antoine ", "de Saint-Exupéry");
        LogicsAuthor.findAuthor(library, "Miguel ", "de Cervantes");
        LogicsAuthor.findAuthor(library, "Antoine de Saint-Exupéry", "de Saint-Exupéry");
        LogicsAuthor.findAuthor(library, "Antoin", "de Saint");


        //Eliminando autores
        System.out.println("----Eliminacion de autores------");
        LogicsAuthor.deleteAuthor(library, "Antoine ", "de Saint-Exupéry");
        LogicsAuthor.deleteAuthor(library, "Miguel ", "de Cervantess");
        LogicsAuthor.deleteAuthor(library, "Antoine de Saint-Exupéry", "de Saint-Exupéry");

        System.out.println("-------------------------------------------------------------");


        //creando usuarios
        System.out.println("----Creando usuarios------");
        User user1 = new User("Juan", "juanperez@gmail.com", "12345678");
        System.out.println(user1);
        User user2 = new User("Maria", "mgarcia@hotmail.com", "87654321");
        System.out.println(user2);
        User user3 = new User("Pepe", "pplopez@aol.com", "Agt425tg");
        System.out.println(user3);
        User user4 = new User("Jose", "josemartines@yahoo.com", "pl35cbnm");
        System.out.println(user4);
        User user5 = new User("Ana", "josemartines@yahoo.com", "pl35cbnm");
        System.out.println(user5);
        User user6 = new User("Jose", "jmartines@yahoo.com", "pl35c48ubnm");
        System.out.println(user6);
        //agregando usuarios a la libreria
        System.out.println("----Agregando usuarios a la libreria------");
        LogicUser.addUser(library, user1);
        LogicUser.addUser(library, user2);
        LogicUser.addUser(library, user1);
        LogicUser.addUser(library, user3);
        LogicUser.addUser(library, user4);
        LogicUser.addUser(library, user5);
        LogicUser.addUser(library, user6);


        library.getUsers().stream().forEach(users -> System.out.println(users.toString()));
        //Busqueda de usuarios
        System.out.println("----Busqueda de usuarios------------");
        LogicUser.findUser(library, "Juan", "juanperez@gmail.com");
        LogicUser.findUser(library, "Maria");
        LogicUser.findUser(library, "pplopez@aol.com");

        //Eliminacion de usuarios
        System.out.println("----Eliminacion de usuarios------------");
        LogicUser.deleteUser(library, "Juan", "juanperez@gmail.com");
        LogicUser.deleteUser(library, "Maria");
        LogicUser.deleteUser(library, "pplopez@aol.com");
        library.getUsers().stream().forEach(users -> System.out.println(users.toString()));
        //Actualizacion de usuarios
        LogicUser.addUser(library, user1);
        LogicUser.addUser(library, user2);
        LogicUser.addUser(library, user3);
        LogicUser.addUser(library, user4);
        System.out.println("----Actualizacion de usuarios------------");
        LogicUser.updateUser(library, "Juan", "juanperez@gmail.com", "name", "Juan Perez");
        LogicUser.updateUser(library, "Maria", "mgarcia@hotmail.com", "email", "magarcia@hotmail.com");
        LogicUser.updateUser(library, "pplopez@aol.com", "email", "pepe@gmail.com");
        LogicUser.updateUser(library, "Jose", "password", "pl35cbnmwtr");

    }
}

