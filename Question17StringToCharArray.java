// Question 17: Write a Java program to get the contents of a given string as a character array.

import java.util.Arrays;

public class Question17StringToCharArray {
    public static void main(String[] args) {
        String text = "Java Exercises.";
        char[] characters = text.toCharArray(); // Copy each character into an array slot.

        System.out.println("Characters: " + Arrays.toString(characters));
    }
}
