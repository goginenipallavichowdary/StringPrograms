// Question 10: Write a Java program to compare a given string to the specified string buffer.

public class Question10CompareStringBuffer {
    public static void main(String[] args) {
        StringBuffer buffer = new StringBuffer("example.com");
        String first = "example.com";
        String second = "Example.com";

        // A StringBuffer can change. Compare the text it currently holds.
        System.out.println(first + " matches " + buffer + "? " + first.contentEquals(buffer));
        System.out.println(second + " matches " + buffer + "? " + second.contentEquals(buffer));
    }
}
