// Question 44: Write a Java program to reverse a string using recursion.

public class Question44ReverseWithRecursion {
    public static void main(String[] args) {
        String text = "The quick brown fox jumps";
        System.out.println("Reversed: " + reverse(text));
    }

    private static String reverse(String text) {
        if (text.length() <= 1) {
            return text; // Zero or one character is already in reverse order.
        }

        // Reverse everything after the first character, then put the first character last.
        return reverse(text.substring(1)) + text.charAt(0);
    }
}
