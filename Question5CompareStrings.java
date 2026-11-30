// Question 5: Write a Java program to compare two strings lexicographically. Two strings are
// lexicographically equal if they are the same length and contain the same characters in the same
// positions.

public class Question5CompareStrings {
    public static void main(String[] args) {
        String first = "This is Exercise 1";
        String second = "This is Exercise 2";
        int result = first.compareTo(second); // A negative number means first comes earlier.

        if (result < 0) {
            System.out.println(first + " comes before " + second);
        } else if (result > 0) {
            System.out.println(first + " comes after " + second);
        } else {
            System.out.println("The two strings are equal.");
        }
    }
}
