// Question 34: Write a Java program to find the second most frequent character in a given string.

import java.util.LinkedHashMap;
import java.util.Map;

public class Question34SecondMostFrequent {
    public static void main(String[] args) {
        String text = "successes";
        Map<Character, Integer> counts = new LinkedHashMap<>(); // Remember the order letters first appear.

        for (char letter : text.toCharArray()) {
            counts.put(letter, counts.getOrDefault(letter, 0) + 1);
        }

        int highest = 0;
        for (int count : counts.values()) {
            highest = Math.max(highest, count);
        }

        Character answer = null;
        int secondHighest = 0;
        for (char letter : counts.keySet()) {
            int count = counts.get(letter);
            // Choose the highest count below the maximum. Keep the first letter in a tie.
            if (count < highest && count > secondHighest) {
                answer = letter;
                secondHighest = count;
            }
        }

        if (answer == null) {
            System.out.println("There is no second distinct frequency.");
        } else {
            System.out.println("Second most frequent: " + answer + " (" + secondHighest + " times)");
        }
    }
}
