// Question 18: Write a Java program to create a unique identifier of a given string.

public class Question18StringHashCode {
    public static void main(String[] args) {
        String text = "Python Exercises.";
        int hash = text.hashCode(); // Equal strings have the same hash. Different strings can share one.

        System.out.println("The hash for " + text + " is " + hash);
    }
}
