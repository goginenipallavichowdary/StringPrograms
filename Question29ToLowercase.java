// Question 29: Write a Java program to convert all the characters in a string to lowercase.

import java.util.Locale;

public class Question29ToLowercase {
    public static void main(String[] args) {
        String text = "The Quick BroWn FoX!";
        String lowercase = text.toLowerCase(Locale.ROOT); // Use the same case rules on any computer.

        System.out.println("Original: " + text);
        System.out.println("Lowercase: " + lowercase);
    }
}
