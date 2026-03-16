package org.example;

import org.example.PasswordGenerator;

public class Main {

    public static void main(String[] args) {
        int passwordLength = 10;
        String generatedPassword = PasswordGenerator.generatePassword(passwordLength);
        System.out.println("Password: " + generatedPassword);
    }
}
