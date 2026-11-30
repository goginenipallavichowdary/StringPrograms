// Question 32: Write a Java program to find the longest palindromic substring within a string.

public class Question32LongestPalindrome {
    public static void main(String[] args) {
        String text = "thequickbrownfoxxofnworbquickthe";
        String longest = "";

        for (int center = 0; center < text.length(); center++) {
            // An odd palindrome has one center ("aba"). An even one has two ("abba").
            String odd = expandFromCenter(text, center, center);
            String even = expandFromCenter(text, center, center + 1);
            if (odd.length() > longest.length()) {
                longest = odd;
            }
            if (even.length() > longest.length()) {
                longest = even;
            }
        }

        System.out.println("Longest palindrome: " + longest);
        System.out.println("Length: " + longest.length());
    }

    private static String expandFromCenter(String text, int left, int right) {
        while (left >= 0 && right < text.length() && text.charAt(left) == text.charAt(right)) {
            left--;
            right++;
        }
        // The last matching letters are one step inside these positions.
        return text.substring(left + 1, right);
    }
}
