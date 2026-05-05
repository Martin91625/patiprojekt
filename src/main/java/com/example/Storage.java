package com.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Storage {
    
    private static File file = new File("data.txt");

    public static void readFile() {
        try {
            tryReadFile();
        } catch (FileNotFoundException e) {
            System.err.println(e.getMessage() + "\nHiba a fájl betöltése közben.");
        }
    }

    private static void tryReadFile() throws FileNotFoundException {
        // rows
        try(Scanner sc = new Scanner(file)) {
            String row = sc.nextLine();
            while(sc.hasNextLine()) {

            }
        }
    }
}
