// Question 6: Write a Java program to compare two strings lexicographically, ignoring case
// differences.

public class Question6CompareIgnoringCase {
    public static void main(String[] args) {
        String first = "This is exercise 1";
        String second = "This is Exercise 1";
        int result = first.compareToIgnoreCase(second); // Uppercase and lowercase letters compare alike.

        if (result == 0) {
            System.out.println("The two strings are equal when case is ignored.");
        } else if (result < 0) {
            System.out.println(first + " comes before " + second);
        } else {
            System.out.println(first + " comes after " + second);
        }
    }
}
