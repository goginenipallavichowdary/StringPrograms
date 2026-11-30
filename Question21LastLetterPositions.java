// Question 21: Write a Java program to get the last index of a string within a string.

public class Question21LastLetterPositions {
    public static void main(String[] args) {
        String text = "The quick brown fox jumps over the lazy dog.";
        System.out.println(text);

        for (char letter = 'a'; letter <= 'z'; letter++) {
            String search = String.valueOf(letter);
            int last = text.lastIndexOf(search); // Find the final position where this text starts.
            System.out.println(search + " -> " + last);
        }
    }
}
