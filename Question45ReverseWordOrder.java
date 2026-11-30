// Question 45: Write a Java program to reverse words in a given string.

public class Question45ReverseWordOrder {
    public static void main(String[] args) {
        String text = "Reverse words in a given string";
        String[] words = text.strip().split("\\s+"); // Split wherever there is whitespace.
        StringBuilder result = new StringBuilder();

        for (int i = words.length - 1; i >= 0; i--) {
            if (result.length() > 0) {
                result.append(' '); // Put one space between words.
            }
            result.append(words[i]);
        }

        System.out.println("Reversed word order: " + result);
    }
}
