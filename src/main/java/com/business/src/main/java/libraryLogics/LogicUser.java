package com.business.src.main.java.libraryLogics;




import com.business.src.main.java.classBase.Library;
import com.business.src.main.java.classBase.User;
import com.business.src.main.java.libraryLogics.UserInterface;

import java.util.List;

public class LogicUser implements UserInterface {


    /**
     * Encuentra el index del usuario en la libreria a base del nombre
     * @param library  La libreria donde se encuentran los usuarios.
     * @param name El nombre del usuario que se desea buscar.
     * @return El indice del usuario en la libreria o -1 si no se encuentra el usuario.
     */
    @Override
    public int findIndexUser(Library library, String name) {
        int index=0;
        for (User user:library.getUsers()){
            if (user.getName().equals(name)){
                return index;
            }
            index++;
        }
        return -1;
    }

    /**
     * Encuentra el index del usuario en la libreria a base del nombre y email
     * @param library  La libreria donde se encuentran los usuarios.
     * @param name El nombre del usuario que se desea buscar.
     * @param email El email del usuario que se desea buscar.
     * @return El indice del usuario en la libreria o -1 si no se encuentra el usuario.
     */
    @Override
    public int findIndexUser(Library library, String name, String email) {
        int index=0;
        for (User user:library.getUsers()){
            if (user.getName().equals(name)&&user.getEmail().equals(email)){
                return index;
            }
            index++;
        }
        return -1;
    }

    /**
     * Encuentra el index del usuario en la libreria a base del email
     * @param library  La libreria donde se encuentran los usuarios.
     * @param email El email del usuario que se desea buscar.
     * @return El indice del usuario en la libreria o -1 si no se encuentra el usuario.
     */
    @Override
    public int findIndexUserEmail(Library library, String email) {
        int index=0;
        for (User user:library.getUsers()){
            if (user.getEmail().equals(email)){
                return index;
            }
            index++;
        }
        return -1;
    }
    /**
     * Agrega un usuario a la libreria.
     * @param library La libreria donde se va a agregar el usuario.
     * @param user El usuario que se va a agregar.
     *              Si el usuario es nulo, se muestra un mensaje de error y se sale del método.
     *              Si el usuario ya existe en la libreria, se muestra un mensaje de error y se sale del método.
     */
    public static void addUser(Library library, User user){
        if (user==null){
            System.out.println("El usuario es nulo");
            return;
        }
        LogicUser logicUser=new LogicUser();
        int indexAuthor=logicUser.findIndexUserEmail(library,  user.getEmail());
        if (indexAuthor==-1){
            library.getUsers().add(user);
            System.out.println("Usuario agregado");


        }else{
            System.out.println("----------");
            System.out.println("El usuario con el correo "+user.getEmail()+" ya existe");
            System.out.println("----------");

        }
    }
    /**
     * Busca el usuario en la libreria por su nombre o email.
     * @param library La libreria donde se va a buscar el usuario.
     * @param data El nombre o email del usuario que se va a buscar.
     *              Si alguno de los parametros es nulo, se muestra un mensaje de error y se sale del método.
     */
    public static void findUser(Library library, String data){
        if (data==null){
            System.out.println("El usuario es nulo");
            return;
        }
        List<User> newUser =library.getUsers().stream()
                .filter(user->user.getName().equals(data)||user.getEmail().equals(data))
                .toList();
        System.out.println("--------");
        if (!newUser.isEmpty()){
            newUser.forEach(user -> System.out.println(user.toString()));
        }else{
            System.out.println("No se encontro el usuario: "+ data);
        }
    }
    /**
     * Busca el usuario en la libreria por su nombre y email.
     * @param library La libreria donde se va a buscar el usuario.
     * @param name El nombre del usuario que se va a buscar.
     * @param email El email del usuario que se va a buscar.
     *              Si alguno de los parametros es nulo, se muestra un mensaje de error y se sale del método.
     */
    public static void findUser(Library library, String name, String email){
        if (name==null||email==null){
            System.out.println("El usuario o el email es nulo");
            return;
        }
        List<User> newUser =library.getUsers().stream()
                .filter(user->user.getName().equals(name)&&user.getEmail().equals(email))
                .toList();
        System.out.println("--------");
        if (!newUser.isEmpty()){
            newUser.forEach(user -> System.out.println(user.toString()));
        }else{
            System.out.println("No se encontro el usuario: "+ name);
        }
    }
    /**
     * Elimina el usuario de la libreria por su nombre o email.
     * @param library La libreria donde se va a eliminar el usuario.
     * @param data El nombre o email del usuario que se va a eliminar.
     *              Si el usuario no existe en la libreria, se muestra un mensaje de error y se sale del método.
     *              Si hay mas de un usuario con el mismo nombre o correo, se muestra un mensaje de error y se sale del método.
     */
    public static void deleteUser(Library library, String data){
        if (data==null){
            System.out.println("El usuario o el email es nulo");
            return;
        }
        List<User> newUser =library.getUsers().stream()
                .filter(user->user.getName().equals(data)||user.getEmail().equals(data))
                .toList();
        System.out.println("--------");
        if(newUser.size()>1){
            System.out.println("Hay mas de un usuario con el mismo nombre o correo, se debe de ser más especifico");
        }else{
            if (!newUser.isEmpty()){
                library.getUsers().remove(newUser.get(0));
                System.out.println("Usuario eliminado"+ data);
            }else{
                System.out.println("No se encontro el usuario: "+ data);
            }
        }
    }
    /**
     * Elimina el usuario de la libreria por su nombre y email.
     * @param library La libreria donde se va a eliminar el usuario.
     * @param name El nombre del usuario que se va a eliminar.
     * @param email El email del usuario que se va a eliminar.
     *              Si el usuario no existe en la libreria, se muestra un mensaje de error y se sale del método.
     *              Si hay mas de un usuario con el mismo nombre y correo, se muestra un mensaje de error y se sale del método.
     */
    public static void deleteUser(Library library, String name, String email){
        if (name==null||email==null){
            System.out.println("El usuario o el email es nulo");
            return;
        }
        List<User> newUser =library.getUsers().stream()
                .filter(user->user.getName().equals(name)&&user.getEmail().equals(email))
                .toList();
        System.out.println("--------");
        if(newUser.size()>1){
            System.out.println("Hay mas de un usuario con el mismo nombre y correo, se debe de ser más especifico");
        }else{
            if (!newUser.isEmpty()){
                library.getUsers().remove(newUser.get(0));
                System.out.println("Usuario eliminado" + name);
            }else{
                System.out.println("No se encontro el usuario: "+ name);
            }
        }
    }
    /**
     * Elimina el usuario de la libreria por su nombre, email y contraseña.
     * @param library La libreria donde se va a eliminar el usuario.
     * @param name El nombre del usuario que se va a eliminar.
     * @param email El email del usuario que se va a eliminar.
     * @param password La contraseña del usuario que se va a eliminar.
     *              Si el usuario no existe en la libreria, se muestra un mensaje de error y se sale del método.
     *              Si hay mas de un usuario con el mismo nombre, correo y contraseña, se muestra un mensaje de error y se sale del método.
     */
    public static void deleteUser(Library library, String name, String email, String password){
        if (name==null||email==null||password==null){
            System.out.println("El usuario, el email o la contraseña es nulo");
            return;
        }
        List<User> newUser =library.getUsers().stream()
                .filter(user->user.getName().equals(name)&&user.getEmail().equals(email)&&user.getPassword().equals(password))
                .toList();
        System.out.println("--------");
            if (!newUser.isEmpty()){
                library.getUsers().remove(newUser.get(0));
                System.out.println("Usuario eliminado"+ name );
            }else{
                System.out.println("No se encontro el usuario: "+ name);
            }
    }
    /**
     * Actualiza un usuario en la libreria.
     * @param library La libreria donde se va a actualizar el usuario.
     * @param name El nombre del usuario que se va a actualizar.
     * @param email El email del usuario que se va a actualizar.
     * @param password La contraseña del usuario que se va a actualizar.
     * @param option La opción que se va a actualizar.
     * @param newValue El nuevo valor de la opción que se va a actualizar.
     *              Si alguno de los parametros es nulo, se muestra un mensaje de error y se sale del método.
     *              Si no se encuentra el usuario en la libreria, se muestra un mensaje de error y se sale del método.
     *              Si hay mas de un usuario con el mismo nombre, email y contraseña se debe de ser más especifico.
     */
    public static void updateUser(Library library, String name, String email, String password, String option ,String newValue){
        if (name==null||email==null||password==null){
            System.out.println("El usuario, el email o la contraseña es nulo");
            return;
        }
        List<User> newUser =library.getUsers().stream()
                .filter(user->user.getName().equals(name)&&user.getEmail().equals( email)&&user.getPassword().equals(password))
                .toList();
        System.out.println("--------");

        if (!newUser.isEmpty()){
            if (newUser.size()>1){
                System.out.println("Hay mas de un usuariocon el mismo nombre, email y contraseña se debe de ser más especifico");
                return;
            }
            LogicUser logicsUser = new LogicUser();
            int indexUser=logicsUser.findIndexUserEmail(library, email);
            switch (option){
                case "name":
                    newUser.get(0).setName(newValue);
                    library.getUsers().set(indexUser, newUser.get(0));
                    System.out.println("Nombre del usuario actualizado");
                    System.out.println(library.getUsers().get(indexUser));
                    break;
                case "email":
                    newUser.get(0).setEmail(newValue);
                    library.getUsers().set(indexUser, newUser.get(0));
                    System.out.println("Correo actualizado");
                    System.out.println(library.getUsers().get(indexUser));
                    break;
                case "password":
                    newUser.get(0).setPassword(newValue);
                    library.getUsers().set(indexUser, newUser.get(0));
                    System.out.println("Contraseña actualizada");
                    System.out.println(library.getUsers().get(indexUser));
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
         * Actualiza el usuario en la libreria segun el nombre, email y opción.
         * @param library La libreria donde se va a actualizar el usuario.
         * @param name El nombre del usuario que se va a actualizar.
         * @param email El correo del usuario que se va a actualizar.
         * @param option La opción para actualizar el usuario.
         *              Si el usuario no existe en la libreria, se muestra un mensaje de error y se sale del método.
         *              Si hay mas de un usuario con el mismo nombre, correo y contraseña, se muestra un mensaje de error y se sale del método.
         *              Si la opción no es valida, se muestra un mensaje de error y se sale del método.
         *              Si el valor es nulo, se muestra un mensaje de error y se sale del método.
         */
    public static void updateUser(Library library, String name, String email,  String option ,String newValue){
        if (name==null||email==null){
            System.out.println("El usuario oel email  es nulo");
            return;
        }
        List<User> newUser =library.getUsers().stream()
                .filter(user->user.getName().equals(name)&&user.getEmail().equals( email))
                .toList();
        System.out.println("--------");

        if (!newUser.isEmpty()){
            if (newUser.size()>1){
                System.out.println("Hay mas de un usuariocon el mismo nombre, email y contraseña se debe de ser más especifico");
                return;
            }
            LogicUser logicsUser = new LogicUser();
            int indexUser=logicsUser.findIndexUserEmail(library, email);
            switch (option){
                case "name":
                    newUser.get(0).setName(newValue);
                    library.getUsers().set(indexUser, newUser.get(0));
                    System.out.println("Nombre del usuario actualizado");
                    System.out.println(library.getUsers().get(indexUser));
                    break;
                case "email":
                    newUser.get(0).setEmail(newValue);
                    library.getUsers().set(indexUser, newUser.get(0));
                    System.out.println("Correo actualizado");
                    System.out.println(library.getUsers().get(indexUser));
                    break;
                case "password":
                    newUser.get(0).setPassword(newValue);
                    library.getUsers().set(indexUser, newUser.get(0));
                    System.out.println("Contraseña actualizada");
                    System.out.println(library.getUsers().get(indexUser));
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
     * Actualiza el usuario en la libreria segun el nombre o email y opción.
     * @param library La libreria donde se va a actualizar el usuario.
     * @param data El nombre o email del usuario que se va a actualizar.
     * @param option La opción para actualizar el usuario.
     *              Si el usuario no existe en la libreria, se muestra un mensaje de error y se sale del método.
     *              Si hay mas de un usuario con el mismo nombre, correo y contraseña, se muestra un mensaje de error y se sale del método.
     *              Si la opción no es valida, se muestra un mensaje de error y se sale del método.
     *              Si el valor es nulo, se muestra un mensaje de error y se sale del método.
     */
    public static void updateUser(Library library, String data, String option ,String newValue){
        if (data==null){
            System.out.println("El usuario o el email  es nulo");
            return;
        }
        List<User> newUser =library.getUsers().stream()
                .filter(user->user.getName().equals(data)||user.getEmail().equals(data))
                .toList();
        System.out.println("--------");

        if (!newUser.isEmpty()){
            if (newUser.size()>1){
                System.out.println("Hay mas de un usuariocon el mismo nombre o email, se debe de ser más especifico");
                return;
            }
            LogicUser logicsUser = new LogicUser();
            int indexUser=logicsUser.findIndexUserEmail(library, newUser.get(0).getEmail() );
            switch (option){
                case "name":
                    newUser.get(0).setName(newValue);
                    library.getUsers().set(indexUser, newUser.get(0));
                    System.out.println("Nombre del usuario actualizado");
                    System.out.println(library.getUsers().get(indexUser));
                    break;
                case "email":
                    newUser.get(0).setEmail(newValue);
                    library.getUsers().set(indexUser, newUser.get(0));
                    System.out.println("Correo actualizado");
                    System.out.println(library.getUsers().get(indexUser));
                    break;
                case "password":
                    newUser.get(0).setPassword(newValue);
                    library.getUsers().set(indexUser, newUser.get(0));
                    System.out.println("Contraseña actualizada");
                    System.out.println(library.getUsers().get(indexUser));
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
