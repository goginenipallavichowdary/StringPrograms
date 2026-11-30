// Question 47: Write a Java program to rearrange a string so that the indexes of equal characters
// are at least d apart.

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Question47SpaceRepeatedCharacters {
    public static void main(String[] args) {
        String text = "accessories";
        int distance = 4; // If an 's' is at index 0, the next 's' can be at index 4 or later.
        Map<Character, Integer> remaining = new LinkedHashMap<>();
        Map<Character, Integer> nextAllowed = new HashMap<>();

        for (char letter : text.toCharArray()) {
            remaining.put(letter, remaining.getOrDefault(letter, 0) + 1);
        }

        StringBuilder result = new StringBuilder();
        for (int position = 0; position < text.length(); position++) {
            Character chosen = null;
            int largestCount = 0;
            // Of the letters we can place here, pick the one with the most copies left.
            for (char letter : remaining.keySet()) {
                int count = remaining.get(letter);
                if (count > largestCount && position >= nextAllowed.getOrDefault(letter, 0)) {
                    chosen = letter;
                    largestCount = count;
                }
            }
            if (chosen == null) {
                System.out.println("No arrangement is possible for distance " + distance + ".");
                return;
            }

            result.append(chosen);
            remaining.put(chosen, largestCount - 1);
            nextAllowed.put(chosen, position + distance); // This letter must wait until that index.
        }

        System.out.println("Distance: " + distance);
        System.out.println("Rearranged string: " + result);
    }
}
