// Question 43: Write a Java program to find the maximum occurring character in a string.

import java.util.LinkedHashMap;
import java.util.Map;

public class Question43MostFrequentCharacter {
    public static void main(String[] args) {
        String text = "test string";
        if (text.isEmpty()) {
            System.out.println("The string is empty.");
            return;
        }

        Map<Character, Integer> counts = new LinkedHashMap<>();
        for (char letter : text.toCharArray()) {
            counts.put(letter, counts.getOrDefault(letter, 0) + 1); // Add one for this occurrence.
        }

        char mostFrequent = text.charAt(0);
        for (char letter : counts.keySet()) {
            if (counts.get(letter) > counts.get(mostFrequent)) {
                mostFrequent = letter; // A tie keeps the earlier letter.
            }
        }
        System.out.println("Most frequent character: " + mostFrequent);
    }
}
