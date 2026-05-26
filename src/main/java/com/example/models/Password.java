package com.example.models;

public class Password {
    
    public static String generate() {
        String smallchars = "qwertzuiopasdfghjklyxcvbnm";
        String bigchars = "qwertzuiopasdfghjklyxcvbnm".toUpperCase();
        String numchars = "0123456789";
        String symbolchars = "=()#[]?;:*$+";
        String[] characters = {smallchars, bigchars, numchars, symbolchars};

        int maxLength = 30;
        int minLength = 10;

        String newPassword = "";
        for (int i = 0; i < (int)(Math.random() * maxLength + 1) + minLength; i++) {
            int index = (int)(Math.random() * characters.length );
            char character = characters[index].charAt((int)(Math.random() * characters[index].length()));
            newPassword += character;
        }
        return newPassword;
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
