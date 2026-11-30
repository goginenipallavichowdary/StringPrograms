// Question 46: Write a Java program to reverse every word in a string using methods.

public class Question46ReverseEachWord {
    public static void main(String[] args) {
        String text = "This is a test string";
        String[] words = text.strip().split("\\s+");

        for (int i = 0; i < words.length; i++) {
            words[i] = reverseWord(words[i]); // Keep each word in the same position.
        }
        System.out.println("Result: " + String.join(" ", words));
    }

    private static String reverseWord(String word) {
        return new StringBuilder(word).reverse().toString(); // Reverse just this word.
    }
}
