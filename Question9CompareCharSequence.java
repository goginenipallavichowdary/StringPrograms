// Question 9: Write a Java program to compare a given string to the specified character sequence.

public class Question9CompareCharSequence {
    public static void main(String[] args) {
        CharSequence sequence = new StringBuilder("example.com");
        String first = "example.com";
        String second = "Example.com";

        // contentEquals compares the characters, including their case.
        System.out.println(first + " matches " + sequence + "? " + first.contentEquals(sequence));
        System.out.println(second + " matches " + sequence + "? " + second.contentEquals(sequence));
    }
}
