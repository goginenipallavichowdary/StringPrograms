// Question 13: Write a Java program to check whether two String objects contain the same data.

public class Question13EqualStrings {
    public static void main(String[] args) {
        String author = "Stephen Edwin King";
        String second = "Walter Winchell";
        String third = "Mike Royko";

        // equals checks the spelling and case of every character.
        System.out.println(author + " equals " + second + "? " + author.equals(second));
        System.out.println(author + " equals " + third + "? " + author.equals(third));
    }
}
