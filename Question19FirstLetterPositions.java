// Question 19: Write a Java program to get the index of all the characters of the alphabet.

public class Question19FirstLetterPositions {
    public static void main(String[] args) {
        String text = "The quick brown fox jumps over the lazy dog.";
        System.out.println(text);

        // indexOf finds the first exact match. The capital 'T' and lowercase 't' are different.
        for (char letter = 'a'; letter <= 'z'; letter++) {
            System.out.println(letter + " -> " + text.indexOf(letter));
        }
    }
}
