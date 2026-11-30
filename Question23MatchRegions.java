// Question 23: Write a Java program to find whether a region in the current string matches a
// region in another string.

public class Question23MatchRegions {
    public static void main(String[] args) {
        String first = "Java and Python are useful.";
        String second = "Today we will try this out: Java and C++.";

        // Compare 8 characters starting at index 0 in first and index 28 in second.
        boolean firstMatch = first.regionMatches(0, second, 28, 8);
        boolean secondMatch = first.regionMatches(9, second, 9, 7);

        System.out.println("Indexes 0-7 and 28-35 match? " + firstMatch);
        System.out.println("Indexes 9-15 in both strings match? " + secondMatch);
    }
}
