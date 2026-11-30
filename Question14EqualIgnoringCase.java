// Question 14: Write a Java program to compare a given string to another string, ignoring case
// considerations.

public class Question14EqualIgnoringCase {
    public static void main(String[] args) {
        String author = "Stephen Edwin King";
        String second = "Walter Winchell";
        String lowercaseName = "stephen edwin king";

        // equalsIgnoreCase lets 'S' and 's' match.
        System.out.println(author + " equals " + second + "? " + author.equalsIgnoreCase(second));
        System.out.println(author + " equals " + lowercaseName + "? " + author.equalsIgnoreCase(lowercaseName));
    }
}
