package week11_design_patterns;

import java.util.Scanner;

public class PasswordCheck {
    public static String checkPassword(String password) {
        String lowerCaseLetters = "abcdefghijklmnopqrstuvwxyz";
        String upperCaseLetters = lowerCaseLetters.toUpperCase();
        String digits = "0123456789";
        String specialChars = "$#!^&_-";
        boolean hasLower = false;
        boolean hasUpper = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        String message = "";
        if(password.length() < 8) {
            message += "Need 8 characters or more. ";
        }
        for(int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if(lowerCaseLetters.contains(String.valueOf(ch))) {
                hasLower = true;
            }
            if (upperCaseLetters.contains(String.valueOf(ch))) {
                hasUpper = true;
            }
            if (digits.contains(String.valueOf(ch))) {
                hasDigit = true;
            }
            if (specialChars.contains(String.valueOf(ch))) {
                hasSpecial = true;
            }
        }
        if(!hasLower) {
            message += "No lower case letters found. ";
        }
        if(!hasUpper) {
            message += "No upper case letters found. ";
        }
        if(!hasDigit) {
            message += "No digits found. ";
        }
        if(!hasSpecial) {
            message += "No special characters found. ";
        }
        if(message.length() == 0) {
            message += "Password is OK. ";
        }
        return message;
    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        String password = sc.nextLine();
        String message = checkPassword(password);
        System.out.println(message);
    }
}
