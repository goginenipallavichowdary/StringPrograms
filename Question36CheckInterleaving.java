// Question 36: Write a Java program to check whether a given string is an interleaving of two
// strings, preserving the order of the characters in each one.

public class Question36CheckInterleaving {
    public static void main(String[] args) {
        String first = "MNO";
        String second = "PQ";

        System.out.println("PMQNO is an interleaving? " + isInterleaving(first, second, "PMQNO"));
        System.out.println("PNQMO is an interleaving? " + isInterleaving(first, second, "PNQMO"));
    }

    private static boolean isInterleaving(String first, String second, String mixed) {
        if (first.length() + second.length() != mixed.length()) {
            return false;
        }
        if (first.isEmpty()) {
            return second.equals(mixed);
        }
        if (second.isEmpty()) {
            return first.equals(mixed);
        }

        // Match the next character, keeping the order of both original strings.
        char next = mixed.charAt(0);
        String rest = mixed.substring(1);
        if (first.charAt(0) == next && isInterleaving(first.substring(1), second, rest)) {
            return true;
        }
        if (second.charAt(0) == next) {
            return isInterleaving(first, second.substring(1), rest);
        }
        return false;
    }
}
