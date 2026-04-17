package com.example;

public class App {
    public static void main(String[] args) {
        int x = 10 / 0; // Bug

        if (true) { // Code smell
            System.out.println("Hello");
        }

        String password = "12345"; // Vulnerability
    }
}
