// Question 1: Write a Java program to get the character at the given index within the String.

public class Question1CharacterAtIndex {
    public static void main(String[] args) {
        String text = "Java Exercises!";
        System.out.println("Original string: " + text);

        // Java counts positions from 0, so index 0 is the first character.
        System.out.println("Character at index 0: " + text.charAt(0));
        System.out.println("Character at index 10: " + text.charAt(10));
    }
}
