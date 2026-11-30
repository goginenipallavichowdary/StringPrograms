// Question 27: Write a Java program to get a substring of a given string between two specified
// positions.

public class Question27ExtractSubstring {
    public static void main(String[] args) {
        String text = "The quick brown fox jumps over the lazy dog.";
        String part = text.substring(10, 25); // Take characters at indexes 10 through 24.

        System.out.println("Original: " + text);
        System.out.println("Substring: " + part);
    }
}
