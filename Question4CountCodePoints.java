// Question 4: Write a Java program to count the Unicode code points in a specified range of a
// string.

public class Question4CountCodePoints {
    public static void main(String[] args) {
        String text = "ramaresource.com";
        int start = 0;
        int end = 9;

        // The count starts at index 0 and stops just before index 9.
        int count = text.codePointCount(start, end);
        System.out.println("Code point count: " + count);
    }
}
