package com.business.src.main.java.libraryLogics;

import com.business.src.main.java.classBase.Book;
import com.business.src.main.java.classBase.Library;
import com.business.src.main.java.libraryLogics.BooksInterface;

import java.util.List;

public class LogicsBooks implements BooksInterface {

    /**
     * Busca el libro en la biblioteca por su titulo.
     * @param library La biblioteca donde se va a buscar el libro.
     * @param title El titulo del libro que se va a buscar.
     * @return El indice donde se encuentra el libro en la biblioteca o -1 si no se encuentra.
     */
    @Override
    public int findIndexBook(Library library, String title) {
        int index=0;
        for (Book book : library.getBooks()) {
            if (book.getTitle().equals(title)) {
                return index;
            }
            index++;
        }
        return -1;
    }

    /**
     * Busca el libro en la biblioteca por su titulo y autor.
     * @param library La biblioteca donde se va a buscar el libro.
     * @param title El titulo del libro que se va a buscar.
     * @param author El autor del libro que se va a buscar.
     * @return El indice donde se encuentra el libro en la biblioteca o -1 si no se encuentra.
     */
    @Override
    public int findIndexBook(Library library, String title, String author) {
        int index=0;
        for (Book book : library.getBooks()) {
            if (book.getTitle().equals(title)&&book.getAuthor().equals(author)) {
                return index;
            }
            index++;
        }
        return -1;

    }

    /**
     * Busca el libro en la biblioteca por su titulo, autor y año de publicación.
     * @param library La biblioteca donde se va a buscar el libro.
     * @param title El titulo del libro que se va a buscar.
     * @param author El autor del libro que se va a buscar.
     * @param publicationYear El año de publicación del libro que se va a buscar.
     * @return El indice donde se encuentra el libro en la biblioteca o -1 si no se encuentra.
     */
    @Override
    public int findIndexBook(Library library, String title, String author, int publicationYear) {
        int index=0;
        for (Book book : library.getBooks()) {
            if (book.getTitle().equals(title)&&book.getAuthor().equals(author)&&book.getPublicationYear()==publicationYear) {
                return index;
            }
            index++;
        }
        return -1;
    }


    /**
     * Busca el libro en la biblioteca por su titulo, autor, año de publicación e isbn.
     * @param library La biblioteca donde se va a buscar el libro.
     * @param title El titulo del libro que se va a buscar.
     * @param author El autor del libro que se va a buscar.
     * @param publicationYear El año de publicación del libro que se va a buscar.
     * @param isbn El isbn del libro que se va a buscar.
     * @return El indice donde se encuentra el libro en la biblioteca o -1 si no se encuentra.
     */
    @Override
    public int findIndexBook(Library library, String title, String author, int publicationYear, String isbn) {
        int index=0;
        for (Book book : library.getBooks()) {
            if (book.getTitle().equals(title)&&book.getAuthor().equals(author)&&book.getPublicationYear()==publicationYear&&book.getIsbn().equals(isbn)) {
                return index;
            }
            index++;
        }
        return -1;
    }

    /**
     * Busca el libro en la biblioteca por su titulo, autor e isbn.
     * @param library La biblioteca donde se va a buscar el libro.
     * @param title El titulo del libro que se va a buscar.
     * @param author El autor del libro que se va a buscar.
     * @param isbn El isbn del libro que se va a buscar.
     * @return El indice donde se encuentra el libro en la biblioteca o -1 si no se encuentra.
     */
    @Override
    public int findIndexBook(Library library, String title, String author, String isbn) {
        int index=0;
        for (Book book : library.getBooks()) {
            if (book.getTitle().equals(title)&&book.getAuthor().equals(author)&&book.getIsbn().equals(isbn)) {
                return index;
            }
            index++;
        }
        return -1;
    }

    /**
     * Busca el libro en la biblioteca por su titulo.
     * @param library La biblioteca donde se va a buscar el libro.
     * @param title El titulo del libro que se va a buscar.
     *              Si es nulo, se muestra un mensaje de error y se sale del método.
     */
    public static void findBook(Library library, String title) {
        if (title==null){
            System.out.println("El titulo es nulo");
            return;
        }
        List<Book> newLib=library.getBooks().stream()
                .filter(book->book.getTitle().equals(title))
                .toList();
        System.out.println("--------");
        //System.out.println(newLib);
        if (!newLib.isEmpty()){
            newLib.forEach(book -> System.out.println(book.toString()));
        }else{
            System.out.println("No se encontro el libro "+ title);
        }
    }
    /**
     * Busca el libro en la biblioteca por su titulo y autor.
     * @param library La biblioteca donde se va a buscar el libro.
     * @param title El titulo del libro que se va a buscar.
     * @param author El autor del libro que se va a buscar.
     *              Si es nulo, se muestra un mensaje de error y se sale del método.
     */
    public static void findBook(Library library, String title, String author) {
        if (title==null||author==null){
            System.out.println("El titulo o el autor es nulo");
            return;
        }
        List<Book> newLib=library.getBooks().stream()
                .filter(book->book.getTitle().equals(title)&&book.getAuthor().equals( author))
                .toList();
        System.out.println("--------");
       // System.out.println(newLib);
        if (!newLib.isEmpty()){
            newLib.forEach(book -> System.out.println(book.toString()));
        }else{
            System.out.println("No se encontro el libro "+ title);
        }
    }
    /**
     * Busca el libro en la biblioteca por su titulo, autor y anio de publicación.
     * @param library La biblioteca donde se va a buscar el libro.
     * @param title El titulo del libro que se va a buscar.
     * @param author El autor del libro que se va a buscar.
     * @param publicationYear El año de publicación del libro que se va a buscar.
     *              Si alguno de los parametros es nulo, se muestra un mensaje de error y se sale del método.
     */
    public static void findBook(Library library, String title, String author, int publicationYear) {
        if (title==null||author==null||publicationYear==0){
            System.out.println("El titulo, el autor o el año de publicacion es nulo");
            return;
        }
        List<Book> newLib=library.getBooks().stream()
                .filter(book->book.getTitle().equals(title)&&book.getAuthor().equals( author)&&book.getPublicationYear()==publicationYear)
                .toList();
        System.out.println("--------");
        //System.out.println(newLib);
        if (!newLib.isEmpty()){
            newLib.forEach(book -> System.out.println(book.toString()));
        }else{
            System.out.println("No se encontro el libro "+ title);
        }
    }
    /**
     * Busca el libro en la biblioteca por su titulo, autor, año de publicación e isbn.
     * @param library La biblioteca donde se va a buscar el libro.
     * @param title El titulo del libro que se va a buscar.
     * @param author El autor del libro que se va a buscar.
     * @param publicationYear El año de publicación del libro que se va a buscar.
     * @param isbn El isbn del libro que se va a buscar.
     *              Si alguno de los parametros es nulo, se muestra un mensaje de error y se sale del método.
     */
    public static void findBook(Library library, String title, String author, int publicationYear, String isbn) {
        if (title==null||author==null||publicationYear==0||isbn==null){
            System.out.println("El titulo, el autor, el año de publicacion, el isbn es nulo");
            return;
        }
        List<Book> newLib=library.getBooks().stream()
                .filter(book->book.getTitle().equals(title)&&book.getAuthor().equals( author)&&book.getPublicationYear()==publicationYear&&book.getIsbn().equals(isbn))
                .toList();
        System.out.println("--------");
       // System.out.println(newLib);
        if (!newLib.isEmpty()){
            newLib.forEach(book -> System.out.println(book.toString()));
        }else{
            System.out.println("No se encontro el libro "+ title);
        }
    }



    /**
     * Agrega un libro a la biblioteca.
     * @param library La biblioteca donde se va a agregar el libro.
     * @param book El libro que se va a agregar.
     *              Si el libro es nulo, se muestra un mensaje de error y se sale del método.
     *              Si el libro ya existe en la biblioteca, se muestra un mensaje de error y se sale del método.
     */
    public static void addBook(Library library, Book book){
        if (book==null){
            System.out.println("El libro es nulo");
            return;
        }
        LogicsBooks logicsBooks = new LogicsBooks();
        int indexAuthor=logicsBooks.findIndexBook(library, book.getTitle(), book.getAuthor(), book.getPublicationYear(), book.getIsbn());
        if (indexAuthor==-1){
            library.getBooks().add(book);
            System.out.println("Libro agregado");
            library.getBooks().stream().forEach(books-> System.out.println(books.toString()));

        }else{
            System.out.println("----------");
            System.out.println("El libro "+ book.getTitle()+" ya existe");
            System.out.println("----------");

        }
    }
    /**
     * Elimina un libro de la biblioteca por su titulo y autor.
     * @param library La biblioteca donde se va a eliminar el libro.
     * @param title El titulo del libro que se va a eliminar.
     * @param author El autor del libro que se va a eliminar.
     *              Si alguno de los parametros es nulo, se muestra un mensaje de error y se sale del método.
     *              Si el libro no existe en la biblioteca, se muestra un mensaje de error y se sale del método.
     */
    public static void deleteBook(Library library, String title, String author){
        if (title==null||author==null){
            System.out.println("El titulo o el autor es nulo");
        }
        List<Book> lib=library.getBooks().stream()
                .filter(book->book.getTitle().equals(title)&&book.getAuthor().equals( author))
                .toList();
        if (lib.size()>1) {
            System.out.println("Hay mas de un libro con el mismo titulo y autor se debe de ser más especifico");
        }else{
            LogicsBooks logicsBooks = new LogicsBooks();
            int indexBook =logicsBooks.findIndexBook(library, title, author);
            if (indexBook != -1){
                library.getBooks().remove(indexBook);
                System.out.println("----------");
                System.out.println("El libro "+title+" de "+author+" fue eliminado");
                System.out.println("-----La lista de libros es-----");
                library.getBooks().forEach(book -> System.out.println(book.toString()));
                System.out.println("----------");

            }else{
                System.out.println("No se encontro el libro "+ title+" de "+author);
            }
        }
    }
    /**
     * Elimina un libro de la biblioteca por su titulo, autor, año de publicación.
     * @param library La biblioteca donde se va a eliminar el libro.
     * @param title El titulo del libro que se va a eliminar.
     * @param author El autor del libro que se va a eliminar.
     * @param publicationYear El anio de publicación del libro que se va a eliminar.
     *              Si alguno de los parametros es nulo, se muestra un mensaje de error y se sale del método.
     *              Si el libro no existe en la biblioteca, se muestra un mensaje de error y se sale del método.
     */
    public static void deleteBook(Library library, String title, String author, int publicationYear){
        if (title==null||author==null||publicationYear==0){
            System.out.println("El titulo, el autor o el año de publicacion es nulo");
        }
        List<Book> lib=library.getBooks().stream()
                .filter(book->book.getTitle().equals(title)&&book.getAuthor().equals(author)&&book.getPublicationYear()==publicationYear)
                .toList();
        if (lib.size()>1) {
            System.out.println("Hay mas de un libro con el mismo titulo , autor y año de publicacion se debe de ser más especifico");

        }else{
            LogicsBooks logicsBooks = new LogicsBooks();
            int indexBook =logicsBooks.findIndexBook(library, title, author, publicationYear);
            if (indexBook != -1){
                library.getBooks().remove(indexBook);
                System.out.println("----------");
                System.out.println("El libro "+title+" de "+author+" del año "+publicationYear+" fue eliminado");
                System.out.println("-----La lista de libros es-----");
                library.getBooks().forEach(book -> System.out.println(book.toString()));
                System.out.println("----------");

            }else{
                System.out.println("No se encontro el libro "+ title+" de "+author+" del año "+publicationYear);
            }
        }
    }
    /**
     * Elimina un libro de la biblioteca por su titulo, autor, isbn.
     * @param library La biblioteca donde se va a eliminar el libro.
     * @param title El titulo del libro que se va a eliminar.
     * @param author El autor del libro que se va a eliminar.
     * @param isbn El isbn del libro que se va a eliminar.
     *              Si alguno de los parametros es nulo, se muestra un mensaje de error y se sale del método.
     *              Si el libro no existe en la biblioteca, se muestra un mensaje de error y se sale del método.
     */
    public static void deleteBook(Library library, String title, String author,  String isbn){
        if (title==null||author==null||isbn==null){
            System.out.println("El titulo, el autor o el isbn es nulo");
        }
        List<Book> lib=library.getBooks().stream()
                .filter(book->book.getTitle().equals(title)&&book.getAuthor().equals(author)&&book.getIsbn().equals(isbn))
                .toList();
        if (lib.size()>1) {
            System.out.println("Hay mas de un libro con el mismo titulo , autor y isbn se debe de ser más especifico");
        }else{
            LogicsBooks logicsBooks = new LogicsBooks();
            int indexBook =logicsBooks.findIndexBook(library, title, author, isbn);
            if (indexBook != -1){
                library.getBooks().remove(indexBook);
                System.out.println("----------");
                System.out.println("El libro "+title+" de "+author+" del isbn "+isbn+" fue eliminado");
                System.out.println("-----La lista de libros es-----");
                library.getBooks().forEach(book -> System.out.println(book.toString()));
                System.out.println("----------");

            }else{
                System.out.println("No se encontro el libro "+ title+" de "+author+" del isbn "+isbn);
            }
        }
    }

    /**
     * Actualiza un libro de la biblioteca.
     * @param library La biblioteca donde se va a actualizar el libro.
     * @param title El titulo del libro que se va a actualizar.
     * @param author El autor del libro que se va a actualizar.
     * @param option La opcion que se va a actualizar.
     * @param newValue El nuevo valor de la opción que se va a actualizar.
     *              Si alguno de los parametros es nulo, se muestra un mensaje de error y se sale del método.
     *              Si el libro no existe en la biblioteca, se muestra un mensaje de error y se sale del método.
     */
    public static void updateBook(Library library, String title, String author,String option, String newValue) {
        if (title==null||author==null||option==null||newValue==null){
            System.out.println("El titulo, el autor, la opcion o el nuevo valor es nulo");
            return;
        }
        List<Book> newLib=library.getBooks().stream()
                .filter(book->book.getTitle().equals(title)&&book.getAuthor().equals( author))
                .toList();
        System.out.println("--------");
        //System.out.println(newLib);
        if (!newLib.isEmpty()){
            if (newLib.size()>1){
                System.out.println("Hay mas de un libro con el mismo titulo y autor se debe de ser más especifico");
                return;
            }
            LogicsBooks logicsBooks = new LogicsBooks();
            int indexAuthor=logicsBooks.findIndexBook(library, title, author);
            switch (option){
                case "title":
                    newLib.get(0).setTitle(newValue);
                    library.getBooks().set(indexAuthor, newLib.get(0));
                    System.out.println("Titulo del libro actualizado");
                    System.out.println(library.getBooks().get(indexAuthor));
                    break;
                case "author":
                    newLib.get(0).setAuthor(newValue);
                    library.getBooks().set(indexAuthor, newLib.get(0));
                    System.out.println("autor del libro actualizado");
                    System.out.println(library.getBooks().get(indexAuthor));
                    break;
                case "publicationYear":
                    newLib.get(0).setPublicationYear(Integer.parseInt(newValue));
                    library.getBooks().set(indexAuthor, newLib.get(0));
                    System.out.println("El año del libro  actualizado");
                    System.out.println(library.getBooks().get(indexAuthor));
                    break;
                case "isbn":
                    newLib.get(0).setIsbn(newValue);
                    library.getBooks().set(indexAuthor, newLib.get(0));
                    System.out.println("El ISBN del libro  actualizado");
                    System.out.println(library.getBooks().get(indexAuthor));
                    break;
                default:
                    System.out.println("La opcion no es valida");
                    break;
            }
        }else{
            System.out.println("No se encontro el libro");
        }
    }
        /**
         * Actualiza un libro de la biblioteca.
         * @param library La biblioteca donde se va a actualizar el libro.
         * @param title El titulo del libro que se va a actualizar.
         * @param author El autor del libro que se va a actualizar.
         * @param publicationYear El año de publicación del libro que se va a actualizar.
         * @param option La opción que se va a actualizar.
         * @param newValue El nuevo valor de la opción que se va a actualizar.
         *              Si alguno de los parametros es nulo, se muestra un mensaje de error y se sale del método.
         *              Si el libro no existe en la biblioteca, se muestra un mensaje de error y se sale del método.
         */
    public static void updateBook(Library library, String title, String author, int publicationYear,String option, String newValue) {
        if (title==null||author==null||publicationYear==0||option==null||newValue==null){
            System.out.println("El titulo, el autor, el año de publicacion, la opcion o el nuevo valor es nulo");
            return;
        }
        List<Book> newLib=library.getBooks().stream()
                .filter(book->book.getTitle().equals(title)&&book.getAuthor().equals( author)&&book.getPublicationYear()==publicationYear)
                .toList();
        System.out.println("--------");
        //System.out.println(newLib);
        if (!newLib.isEmpty()){
            if (newLib.size()>1){
                System.out.println("Hay mas de un libro con el mismo titulo, autor y año de publicacion se debe de ser más especifico");
                return;
            }
            LogicsBooks logicsBooks = new LogicsBooks();
            int indexAuthor=logicsBooks.findIndexBook(library, title, author,publicationYear);
            switch (option){
                case "title":
                    newLib.get(0).setTitle(newValue);
                    library.getBooks().set(indexAuthor, newLib.get(0));
                    System.out.println("Titulo del libro actualizado");
                    System.out.println(library.getBooks().get(indexAuthor));
                    break;
                case "author":
                    newLib.get(0).setAuthor(newValue);
                    library.getBooks().set(indexAuthor, newLib.get(0));
                    System.out.println("autor del libro actualizado");
                    System.out.println(library.getBooks().get(indexAuthor));
                    break;
                case "publicationYear":
                    newLib.get(0).setPublicationYear(Integer.parseInt(newValue));
                    library.getBooks().set(indexAuthor, newLib.get(0));
                    System.out.println("El año del libro  actualizado");
                    System.out.println(library.getBooks().get(indexAuthor));
                    break;
                case "isbn":
                    newLib.get(0).setIsbn(newValue);
                    library.getBooks().set(indexAuthor, newLib.get(0));
                    System.out.println("El ISBN del libro  actualizado");
                    System.out.println(library.getBooks().get(indexAuthor));
                    break;
                default:
                    System.out.println("La opcion no es valida");
                    break;
            }
        }else{
            System.out.println("No se encontro el libro");
        }
    }
        /**
         * Actualiza un libro de la biblioteca.
         * @param library La biblioteca donde se va a actualizar el libro.
         * @param title El titulo del libro que se va a actualizar.
         * @param author El autor del libro que se va a actualizar.
         * @param isbn El isbn del libro que se va a actualizar.
         * @param option La opción que se va a actualizar.
         * @param newValue El nuevo valor de la opción que se va a actualizar.
         *              Si alguno de los parametros es nulo, se muestra un mensaje de error y se sale del método.
         *              Si el libro no existe en la biblioteca, se muestra un mensaje de error y se sale del método.
         */
    public static void updateBook(Library library, String title, String author,String isbn ,String option, String newValue) {
        if (title==null||author==null||isbn==null||option==null||newValue==null){
            System.out.println("El titulo, el autor, el isbn ,la opcion o el nuevo valor es nulo");
            return;
        }
        List<Book> newLib=library.getBooks().stream()
                .filter(book->book.getTitle().equals(title)&&book.getAuthor().equals( author)&&book.getIsbn().equals(isbn))
                .toList();
        System.out.println("--------");
        System.out.println(newLib);
        if (!newLib.isEmpty()){
            if (newLib.size()>1){
                System.out.println("Hay mas de un libro con el mismo titulo, autor y isbn se debe de ser más especifico");
                return;
            }
            LogicsBooks logicsBooks = new LogicsBooks();
            int indexAuthor=logicsBooks.findIndexBook(library, title, author);
            switch (option){
                case "title":
                    newLib.get(0).setTitle(newValue);
                    library.getBooks().set(indexAuthor, newLib.get(0));
                    System.out.println("Titulo del libro actualizado");
                    System.out.println(library.getBooks().get(indexAuthor));
                    break;
                case "author":
                    newLib.get(0).setAuthor(newValue);
                    library.getBooks().set(indexAuthor, newLib.get(0));
                    System.out.println("autor del libro actualizado");
                    System.out.println(library.getBooks().get(indexAuthor));
                    break;
                case "publicationYear":
                    newLib.get(0).setPublicationYear(Integer.parseInt(newValue));
                    library.getBooks().set(indexAuthor, newLib.get(0));
                    System.out.println("El año del libro  actualizado");
                    System.out.println(library.getBooks().get(indexAuthor));
                    break;
                case "isbn":
                    newLib.get(0).setIsbn(newValue);
                    library.getBooks().set(indexAuthor, newLib.get(0));
                    System.out.println("El ISBN del libro  actualizado");
                    System.out.println(library.getBooks().get(indexAuthor));
                    break;
                default:
                    System.out.println("La opcion no es valida");
                    break;
            }
        }else{
            System.out.println("No se encontro el libro");
        }
    }
    public static void updateBook(Library library, String title, String author,int publicationYear,String isbn ,String option, String newValue) {
        if (title==null||author==null||publicationYear==0||isbn==null||option==null||newValue==null){
            System.out.println("El titulo, el autor, el año de publicacion, el isbn ,la opcion o el nuevo valor es nulo");
            return;
        }
        List<Book> newLib=library.getBooks().stream()
                .filter(book->book.getTitle().equals(title)&&book.getAuthor().equals( author)&&book.getPublicationYear()==publicationYear&&book.getIsbn().equals(isbn))
                .toList();
        System.out.println("--------");
       // System.out.println(newLib);
        if (!newLib.isEmpty()){
            LogicsBooks logicsBooks = new LogicsBooks();
            int indexAuthor=logicsBooks.findIndexBook(library, title, author);
            switch (option){
                case "title":
                    newLib.get(0).setTitle(newValue);
                    library.getBooks().set(indexAuthor, newLib.get(0));
                    System.out.println("Titulo del libro actualizado");
                    System.out.println(library.getBooks().get(indexAuthor));
                    break;
                case "author":
                    newLib.get(0).setAuthor(newValue);
                    library.getBooks().set(indexAuthor, newLib.get(0));
                    System.out.println("autor del libro actualizado");
                    System.out.println(library.getBooks().get(indexAuthor));
                    break;
                case "publicationYear":
                    newLib.get(0).setPublicationYear(Integer.parseInt(newValue));
                    library.getBooks().set(indexAuthor, newLib.get(0));
                    System.out.println("El año del libro  actualizado");
                    System.out.println(library.getBooks().get(indexAuthor));
                    break;
                case "isbn":
                    newLib.get(0).setIsbn(newValue);
                    library.getBooks().set(indexAuthor, newLib.get(0));
                    System.out.println("El ISBN del libro  actualizado");
                    System.out.println(library.getBooks().get(indexAuthor));
                    break;
                default:
                    System.out.println("La opcion no es valida");
                    break;
            }
        }else{
            System.out.println("No se encontro el libro");
        }
    }
}
