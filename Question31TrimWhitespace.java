// Question 31: Write a Java program to trim any leading or trailing whitespace from a given
// string.

public class Question31TrimWhitespace {
    public static void main(String[] args) {
        String text = "  Java Exercises  ";
        String trimmed = text.strip(); // Remove whitespace from both ends and keep the space between words.

        // The brackets make it easy to see which spaces were removed.
        System.out.println("Original: [" + text + "]");
        System.out.println("Trimmed: [" + trimmed + "]");
    }
}
