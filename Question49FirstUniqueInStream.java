// Question 49: Write a Java program to find the first non-repeating character after each character
// arrives in a stream.

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

public class Question49FirstUniqueInStream {
    public static void main(String[] args) {
        String stream = "godisgood";
        Map<Character, Integer> counts = new HashMap<>();
        Queue<Character> candidates = new ArrayDeque<>(); // The earliest candidate stays at the front.

        for (char letter : stream.toCharArray()) {
            int count = counts.getOrDefault(letter, 0) + 1;
            counts.put(letter, count);
            if (count == 1) {
                candidates.add(letter);
            }

            // Remove repeated letters from the front until the first remaining letter is unique.
            while (!candidates.isEmpty() && counts.get(candidates.peek()) > 1) {
                candidates.remove();
            }
            if (candidates.isEmpty()) {
                System.out.println("Reading " + letter + " -> no unique character yet");
            } else {
                System.out.println("Reading " + letter + " -> first unique: " + candidates.peek());
            }
        }
    }
}
