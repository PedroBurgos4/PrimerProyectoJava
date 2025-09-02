package com.business.src.main.java.libraryLogics;

import com.business.src.main.java.classBase.Library;

public interface UserInterface {
    int findIndexUser(Library library, String name);
    int findIndexUser(Library library, String name, String email);
    int findIndexUserEmail(Library library, String email);


}
