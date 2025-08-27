package com.libraryLogics;

import com.classBase.Author;
import com.classBase.Library;

import java.util.List;

public class LogicsAuthor {
    public static int findIndexAuthor(Library library, String authorName){
        int index=0;
        for (Author author : library.getAuthors()) {
            if (author.getName().equals(authorName)){
                return index;
            }
            index++;
        }
        return -1;
    }
    public static void addAuthor(Library library, Author author){
        int indexAuthor=findIndexAuthor(library, author.getName());
        if (indexAuthor==-1){
        library.getAuthors().add(author);
        System.out.println("Autor agregado");
        System.out.println(library.getAuthors());

        }else{
            System.out.println("----------");
            System.out.println("El autor "+author.getName()+" ya existe");
            System.out.println("----------");

        }
    }
    public static void deleteAuthor(Library library, String authorName){
        int indexAuthor=findIndexAuthor(library, authorName);
        if (indexAuthor != -1){
            library.getAuthors().remove(indexAuthor);
            System.out.println("----------");
            System.out.println("Autor "+authorName+" eliminado");
            System.out.println(library.getAuthors());
            System.out.println("----------");

        }else{
            System.out.println("No se encontro el autor "+ authorName);
        }
    }

    public static void updateAuthor(Library library, String authorName,String option, String newValue) {
        List<Author> newLib=library.getAuthors().stream()
                .filter(author->author.getName().equals(authorName))
                .toList();
        System.out.println("--------");
        System.out.println(newLib);
        if (!newLib.isEmpty()){
            int indexAuthor=findIndexAuthor(library, authorName);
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
            }
        }else{
            System.out.println("No se encontro el autor");
        }
    }

}
