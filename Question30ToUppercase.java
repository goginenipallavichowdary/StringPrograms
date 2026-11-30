// Question 30: Write a Java program to convert all the characters in a string to uppercase.

import java.util.Locale;

public class Question30ToUppercase {
    public static void main(String[] args) {
        String text = "The Quick BroWn FoX!";
        String uppercase = text.toUpperCase(Locale.ROOT); // Use the same case rules on any computer.

        System.out.println("Original: " + text);
        System.out.println("Uppercase: " + uppercase);
    }
}
