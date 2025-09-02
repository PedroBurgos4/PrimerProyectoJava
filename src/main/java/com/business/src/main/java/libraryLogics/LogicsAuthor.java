package com.business.src.main.java.libraryLogics;

import com.business.src.main.java.classBase.Author;
import com.business.src.main.java.classBase.Library;

import java.util.List;

public class LogicsAuthor {
    /**
     * Encuentra el indice de un autor en la libreria por el nombre y el apellido.
     * @param library La libreria donde se va a buscar el autor.
     * @param authorName El nombre del autor.
     * @param authorLastName El apellido del autor.
     * @return El indice del autor en la libreria, o -1 si no se encuentra.
     */
    public static int findIndexAuthor(Library library, String authorName, String authorLastName){
        int index=0;
        for (Author author : library.getAuthors()) {
            if (author.getName().equals(authorName)&&author.getLastName().equals(authorLastName)){
                return index;
            }
            index++;
        }
        return -1;
    }
    /**
     * Encuentra el autor en la libreria por su nombre y apellido.
     * @param library La libreria donde se va a buscar el autor.
     * @param authorName El nombre del autor.
     * @param authorLastName El apellido del autor.
     */
    public static void findAuthor(Library library, String authorName, String authorLastName) {
        List<Author> newLib=library.getAuthors().stream()
                .filter(author->author.getName().equals(authorName)||author.getLastName().equals(authorLastName))
                .toList();
        if (!newLib.isEmpty()) {
            newLib.forEach(author -> System.out.println(author.toString()));
        }else{
            System.out.println("No se encontro el autor "+ authorName+" "+authorLastName);
        }

    }
    /**
     * Agrega un autor a la libreria.
     * @param library La libreria donde se va a agregar el autor.
     * @param author El autor que se va a agregar.
     *              Si el autor es nulo, se muestra un mensaje de error y se sale del método.
     *              Si el autor ya existe en la libreria, se muestra un mensaje de error y se sale del método.
     */
    public static void addAuthor(Library library, Author author){
        if (author==null){
            System.out.println("El autor es nulo");
            return;
        }
        int indexAuthor=findIndexAuthor(library, author.getName(), author.getLastName());
        if (indexAuthor==-1){
        library.getAuthors().add(author);
        System.out.println("Autor agregado");
        library.getAuthors().stream().forEach(author1-> System.out.println(author1.toString()));

        }else{
            System.out.println("----------");
            System.out.println("El autor "+author.getName()+" "+author.getLastName()+" ya existe");
            System.out.println("----------");

        }
    }
    /**
     * Elimina un autor de la libreria.
     * @param library La libreria donde se va a eliminar el autor.
     * @param authorName El nombre del autor que se va a eliminar.
     * @param authorLastName El apellido del autor que se va a eliminar.
     *              Si alguno de los parametros es nulo, se muestra un mensaje de error y se sale del método.
     *              Si el autor no existe en la libreria, se muestra un mensaje de error y se sale del método.
     */
    public static void deleteAuthor(Library library, String authorName, String authorLastName){
        if (authorName==null||authorLastName==null){
            System.out.println("El nombre o apellido del autor es nulo");
            return;
        }
        int indexAuthor=findIndexAuthor(library, authorName, authorLastName);
        if (indexAuthor != -1){
            library.getAuthors().remove(indexAuthor);
            System.out.println("----------");
            System.out.println("Autor "+authorName+" "+authorLastName+" eliminado");
            library.getAuthors().forEach(author -> System.out.println(author.toString()));
            System.out.println("----------");

        }else{
            System.out.println("No se encontro el autor "+ authorName+" "+authorLastName);
        }
    }

    /**
     * Actualiza un autor en la libreria.
     * @param library La libreria donde se va a actualizar el autor.
     * @param authorName El nombre del autor que se va a actualizar.
     * @param authorLastName El apellido del autor que se va a actualizar.
     * @param option La opción que se va a actualizar. Las opciones válidas son "name", "lastName" y "biography".
     * @param newValue El nuevo valor de la opción que se va a actualizar.
     *              Si alguno de los parametros es nulo, se muestra un mensaje de error y se sale del método.
     *              Si el autor no existe en la libreria, se muestra un mensaje de error y se sale del método.
     */
    public static void updateAuthor(Library library, String authorName, String authorLastName,String option, String newValue) {
        if (authorName==null||authorLastName==null||option==null||newValue==null){
            System.out.println("El nombre, el apellido del autor, la opcion o el nuevo valor es nulo");
            return;
        }
        List<Author> newLib=library.getAuthors().stream()
                .filter(author->author.getName().equals(authorName)&&author.getLastName().equals(authorLastName))
                .toList();
        System.out.println("--------");
        System.out.println(newLib);
        if (!newLib.isEmpty()){
            int indexAuthor=findIndexAuthor(library, authorName, authorLastName);
            switch (option){
                case "name":
                    newLib.get(0).setName(newValue);
                    library.getAuthors().set(indexAuthor, newLib.get(0));
                    System.out.println("Nombre de autor actualizado");
                    System.out.println(library.getAuthors().get(indexAuthor));
                    break;
                case "lastName":
                    newLib.get(0).setLastName(newValue);
                    library.getAuthors().set(indexAuthor, newLib.get(0));
                    System.out.println("Apellido de autor actualizado");
                    System.out.println(library.getAuthors().get(indexAuthor));
                    break;
                case "biography":
                    newLib.get(0).setBiography(newValue);
                    library.getAuthors().set(indexAuthor, newLib.get(0));
                    System.out.println("Biografia de autor actualizada");
                    System.out.println(library.getAuthors().get(indexAuthor));
                    break;
                default:
                    System.out.println("La opcion no es valida");
                    break;
            }
        }else{
            System.out.println("No se encontro el autor");
        }
    }


}
