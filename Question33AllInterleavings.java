// Question 33: Write a Java program to find all interleavings of given strings.

import java.util.LinkedHashSet;
import java.util.Set;

public class Question33AllInterleavings {
    public static void main(String[] args) {
        String first = "WX";
        String second = "YZ";
        Set<String> results = new LinkedHashSet<>(); // Show each result once, in discovery order.
        collectInterleavings(first, second, "", results);

        for (String result : results) {
            System.out.println(result);
        }
    }

    private static void collectInterleavings(String first, String second, String prefix, Set<String> results) {
        if (first.isEmpty() || second.isEmpty()) {
            results.add(prefix + first + second); // Only one string still has characters to add.
            return;
        }

        // Try the next character from each string. Letters from each keep their original order.
        collectInterleavings(first.substring(1), second, prefix + first.charAt(0), results);
        collectInterleavings(first, second.substring(1), prefix + second.charAt(0), results);
    }
}
