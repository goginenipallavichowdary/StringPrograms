// Question 38: Write a Java program to remove duplicate characters from a string and print the
// result.

public class Question38RemoveDuplicateCharacters {
    public static void main(String[] args) {
        String text = "ramaresource.com";
        StringBuilder result = new StringBuilder();

        for (char letter : text.toCharArray()) {
            // A position of -1 means this character has not been added yet.
            if (result.indexOf(String.valueOf(letter)) == -1) {
                result.append(letter);
            }
        }

        System.out.println("After removing duplicates: " + result);
    }
}
