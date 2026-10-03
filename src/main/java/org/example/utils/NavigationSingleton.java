package org.example.utils;

public class NavigationSingleton {
    private static final Navigation instance = new Navigation();

    public static Navigation getInstance()
    {
        return instance;
    }
}
