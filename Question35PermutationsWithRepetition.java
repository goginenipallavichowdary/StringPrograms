// Question 35: Write a Java program to print all permutations of a given string with repetition.

public class Question35PermutationsWithRepetition {
    public static void main(String[] args) {
        String letters = "PQR";
        // Build strings as long as the input. Each position can use P, Q, or R.
        printArrangements(letters, "", letters.length());
    }

    private static void printArrangements(String letters, String prefix, int placesLeft) {
        if (placesLeft == 0) {
            System.out.println(prefix); // Every position now has a letter.
            return;
        }

        for (int i = 0; i < letters.length(); i++) {
            char letter = letters.charAt(i);
            if (letters.indexOf(letter) == i) { // Try each different letter once at this position.
                printArrangements(letters, prefix + letter, placesLeft - 1);
            }
        }
    }
}
