// Question 41: Write a Java program to remove every character from one string that also appears in
// a second string.

public class Question41RemoveMaskCharacters {
    public static void main(String[] args) {
        String text = "the quick brown fox";
        String mask = "queen";
        StringBuilder result = new StringBuilder();

        for (char letter : text.toCharArray()) {
            if (mask.indexOf(letter) == -1) { // Keep the character only if it is absent from the mask.
                result.append(letter);
            }
        }

        System.out.println("Result: " + result);
    }
}
