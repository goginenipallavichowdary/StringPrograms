// Question 25: Write a Java program to replace each substring of a given string that matches the
// given regular expression with the given replacement.

public class Question25ReplaceRegexMatches {
    public static void main(String[] args) {
        String text = "The quick brown fox jumps over the lazy dog.";
        String pattern = "\\bfox\\b"; // The word boundaries match the whole word "fox".
        String changed = text.replaceAll(pattern, "cat");

        System.out.println("Original: " + text);
        System.out.println("New string: " + changed);
    }
}
