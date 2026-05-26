package com.example.models;

public class Password {
    
    public static String generate() {
        return "Secret123=$[)";
    }

    public static boolean isValid(String password) {
        boolean valid = false;
        String reg = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[\\=\\(\\)\\#\\[\\]\\?\\;\\:\\*\\$\\+]).{3,}$";
        if (password.matches(reg)) {
            valid = true;
        }
        System.out.println(valid);
        return valid;
    }
}
