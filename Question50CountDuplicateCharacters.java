// Question 50: Write a Java program to count and print all the duplicates in the input string.

import java.util.LinkedHashMap;
import java.util.Map;

public class Question50CountDuplicateCharacters {
    public static void main(String[] args) {
        String text = "ramaresource.com";
        Map<Character, Integer> counts = new LinkedHashMap<>(); // Keep the order of first appearance.

        for (char letter : text.toCharArray()) {
            counts.put(letter, counts.getOrDefault(letter, 0) + 1); // A new letter starts at zero.
        }

        System.out.println("Duplicate characters in " + text + ":");
        boolean foundDuplicate = false;
        for (char letter : counts.keySet()) {
            int count = counts.get(letter);
            if (count > 1) {
                System.out.println(letter + " appears " + count + " times");
                foundDuplicate = true;
            }
        }
        if (!foundDuplicate) {
            System.out.println("No duplicates.");
        }
    }
}
