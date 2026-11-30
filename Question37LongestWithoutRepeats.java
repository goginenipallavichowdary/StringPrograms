// Question 37: Write a Java program to find the length of the longest substring without repeating
// characters.

import java.util.HashSet;
import java.util.Set;

public class Question37LongestWithoutRepeats {
    public static void main(String[] args) {
        String text = "pickoutthelongestsubstring";
        String longest = "";

        for (int start = 0; start < text.length(); start++) {
            Set<Character> seen = new HashSet<>();
            int end = start;

            // Grow the substring until the next letter has already appeared in it.
            while (end < text.length() && seen.add(text.charAt(end))) {
                end++;
            }
            if (end - start > longest.length()) {
                longest = text.substring(start, end);
            }
        }

        System.out.println("Longest substring: " + longest);
        System.out.println("Length: " + longest.length());
    }
}
