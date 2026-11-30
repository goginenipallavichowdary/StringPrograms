// Question 39: Write a Java program to find the first non-repeating character in a string.

public class Question39FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        String text = "gibblegabbler";

        for (char letter : text.toCharArray()) {
            // A letter occurs once when its first and last positions are the same.
            if (text.indexOf(letter) == text.lastIndexOf(letter)) {
                System.out.println("First non-repeating character: " + letter);
                return; // The first match is the answer.
            }
        }

        System.out.println("No character appears just once.");
    }
}
