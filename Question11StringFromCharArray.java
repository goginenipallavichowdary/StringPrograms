// Question 11: Write a Java program to create a new String object with the contents of a character
// array.

public class Question11StringFromCharArray {
    public static void main(String[] args) {
        char[] digits = {'2', '3', '4'};
        String pages = new String(digits); // Join the characters into one string.

        System.out.println("The book contains " + pages + " pages.");
    }
}
