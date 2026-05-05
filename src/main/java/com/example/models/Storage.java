package com.example.models;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Storage {
    
    private final static File FILENAME = new File("users.txt");

    public static List<User> readFile() {
        try {
            return tryReadFile();
        } catch (FileNotFoundException e) {
            System.err.println(e.getMessage() + "\nHiba a fájl betöltése közben.");
            return new ArrayList<>();
        }
    }

    private static List<User> tryReadFile() throws FileNotFoundException {
        List<User> userList = new ArrayList<>();
        try(Scanner sc = new Scanner(FILENAME)) {
            sc.nextLine();
            while(sc.hasNextLine()) {
                String[] row = sc.nextLine().split(":");
                User user = new User();
                user.setUsername(row[0]);
                user.setPassword(row[1]);
                user.setRole(row[2]);
                
                userList.add(user);
            }
        }
        return userList;
    }
}
