// Question 40: Write a Java program to divide a string into n equal parts.

public class Question40DivideIntoEqualParts {
    public static void main(String[] args) {
        String text = "abcdefghijklmnopqrstuvwxy";
        int parts = 5;

        if (parts <= 0 || text.length() % parts != 0) {
            System.out.println("Choose a positive number of parts that divides the length evenly.");
            return;
        }

        int partLength = text.length() / parts;
        for (int part = 0; part < parts; part++) {
            int start = part * partLength; // Each piece starts where the previous one ended.
            System.out.println(text.substring(start, start + partLength));
        }
    }
}
