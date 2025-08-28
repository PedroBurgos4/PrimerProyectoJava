package com.libraryLogics;

import com.classBase.Author;
import com.classBase.Library;

import java.util.List;

public class LogicsAuthor {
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
