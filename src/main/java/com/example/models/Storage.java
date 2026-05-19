package com.example.models;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Storage {
    
    private final static File FILENAME = new File("users.txt");
    private final static String HEADER = "username:password:role\n";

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

    public static void writeToFile(List<User> userList){
        try {
            tryWriteToFile(userList);
        } catch (IOException e) {
            System.err.println(e.getMessage() + "\nHiba a fájlba írás közben");
        }
    }

    private static void tryWriteToFile(List<User> userList) throws IOException {
        try(FileWriter filewriter = new FileWriter(FILENAME)) {
            filewriter.write(HEADER);
            for (User user : userList) {
                filewriter.write(user.getUsername() + ":" + user.getPassword() + ":" + user.getRole() + "\n");
            }
        }
    }
}
