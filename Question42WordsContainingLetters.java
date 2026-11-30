// Question 42: Write a Java program to print the list items that contain all the letters of a
// given word, including repeated letters.

public class Question42WordsContainingLetters {
    public static void main(String[] args) {
        String[] words = {"rabbit", "bribe", "dog"};
        String required = "bib";

        for (String word : words) {
            if (containsLetters(word, required)) {
                System.out.println(word);
            }
        }
    }

    private static boolean containsLetters(String word, String required) {
        StringBuilder available = new StringBuilder(word);
        for (char letter : required.toCharArray()) {
            int position = available.indexOf(String.valueOf(letter));
            if (position == -1) {
                return false;
            }
            // Use each letter once. For "bib", we need two separate b's.
            available.deleteCharAt(position);
        }
        return true;
    }
}
