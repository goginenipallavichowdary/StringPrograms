// Question 22: Write a Java program to get the length of a given string.

public class Question22StringLength {
    public static void main(String[] args) {
        String text = "example.com";
        int length = text.length(); // The dot counts as one character too.

        System.out.println("The length of " + text + " is " + length);
    }
}
