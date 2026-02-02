package com.revconnect.util;

import com.revconnect.model.User;

public class SessionManager {
    
    private static User currentUser;

    // Private constructor to prevent instantiation
    private SessionManager() {}

    public static void login(User user) {
        currentUser = user;
    }

    public static void logout() {
        currentUser = null;
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    public static boolean isLoggedIn() {
        return currentUser != null;
    }
}
