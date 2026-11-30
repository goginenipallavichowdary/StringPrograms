// Question 28: Write a Java program to create a character array containing the contents of a
// string.

public class Question28CopyStringToArray {
    public static void main(String[] args) {
        String text = "Java Exercises.";
        char[] characters = new char[text.length()];

        // Copy the whole string into the array, starting at array index 0.
        text.getChars(0, text.length(), characters, 0);
        System.out.println(characters); // println can display a char array as a line of text.
    }
}
