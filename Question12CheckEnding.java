// Question 12: Write a Java program to check whether a given string ends with the contents of
// another string.

public class Question12CheckEnding {
    public static void main(String[] args) {
        String plural = "Python Exercises";
        String singular = "Python Exercise";
        String ending = "se";

        // endsWith checks the final characters in each string.
        System.out.println(plural + " ends with " + ending + "? " + plural.endsWith(ending));
        System.out.println(singular + " ends with " + ending + "? " + singular.endsWith(ending));
    }
}
