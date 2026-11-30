// Question 24: Write a Java program to replace a specified character with another character.

public class Question24ReplaceCharacter {
    public static void main(String[] args) {
        String text = "The quick brown fox jumps over the lazy dog.";
        String changed = text.replace('d', 'f'); // Change every lowercase 'd' to 'f'.

        System.out.println("Original: " + text);
        System.out.println("New string: " + changed);
    }
}
