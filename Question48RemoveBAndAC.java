// Question 48: Write a Java program to remove "b" and "ac" from a given string.

public class Question48RemoveBAndAC {
    public static void main(String[] args) {
        String text = "abrambabasc";
        String result = text.replace("b", ""); // An empty replacement removes each lowercase b.

        while (result.contains("ac")) {
            result = result.replace("ac", ""); // Removing one pair can bring another a and c together.
        }

        System.out.println("Original: " + text);
        System.out.println("Result: " + result);
    }
}
