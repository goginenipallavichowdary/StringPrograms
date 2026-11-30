// Question 8: Write a Java program to test if a given string contains the specified sequence of
// char values.

public class Question8ContainsSequence {
    public static void main(String[] args) {
        String text = "PHP Exercises and Python Exercises";
        String search = "and";

        boolean found = text.contains(search); // Look for these letters together, in this order.
        System.out.println("Contains '" + search + "'? " + found);
    }
}
