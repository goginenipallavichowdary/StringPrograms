// Question 26: Write a Java program to check whether a given string starts with the contents of
// another string.

public class Question26CheckBeginning {
    public static void main(String[] args) {
        String first = "Red is favorite color.";
        String second = "Orange is also my favorite color.";
        String beginning = "Red";

        // startsWith checks the characters at the beginning.
        System.out.println(first + " starts with Red? " + first.startsWith(beginning));
        System.out.println(second + " starts with Red? " + second.startsWith(beginning));
    }
}
