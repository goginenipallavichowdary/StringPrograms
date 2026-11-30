// Question 2: Write a Java program to get the character (Unicode code point) at the given index
// within the String.

public class Question2CodePointAtIndex {
    public static void main(String[] args) {
        String text = "google.com";
        System.out.println("Original string: " + text);

        // codePointAt gives the Unicode number for the character at that index.
        System.out.println("Code point at index 0: " + text.codePointAt(0));
        System.out.println("Code point at index 5: " + text.codePointAt(5));
    }
}
