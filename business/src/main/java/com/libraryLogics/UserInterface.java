package com.libraryLogics;

import com.classBase.Library;

public interface UserInterface {
    int findIndexUser(Library library, String name);
    int findIndexUser(Library library, String name, String email);
    int findIndexUserEmail(Library library, String email);


}
