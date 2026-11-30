// Question 3: Write a Java program to get the character (Unicode code point) before the specified
// index within the String.

public class Question3CodePointBeforeIndex {
    public static void main(String[] args) {
        String text = "ramaresource.com";
        System.out.println("Original string: " + text);

        // Before index 1 is 'r'. Before index 11 is 'c'.
        System.out.println("Code point before index 1: " + text.codePointBefore(1));
        System.out.println("Code point before index 11: " + text.codePointBefore(11));
    }
}
