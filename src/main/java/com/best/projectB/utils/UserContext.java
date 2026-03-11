package com.best.projectB.utils;

public class UserContext {
    private static final ThreadLocal<UserInfo> currentUser = new ThreadLocal<>();

    public static void setUser(UserInfo user) {
        currentUser.set(user);
    }

    public static UserInfo getUser() {
        return currentUser.get();
    }

    public static void clearUser() {
        currentUser.remove();
    }
}