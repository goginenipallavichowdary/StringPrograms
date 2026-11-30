// Question 16: Write a Java program to get the contents of a given string as a byte array.

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class Question16StringToBytes {
    public static void main(String[] args) {
        String text = "This is a sample String.";
        byte[] bytes = text.getBytes(StandardCharsets.UTF_8); // UTF-8 is a way to store text as bytes.

        System.out.println("Bytes: " + Arrays.toString(bytes));
        String restored = new String(bytes, StandardCharsets.UTF_8); // Read the bytes using the same encoding.
        System.out.println("The new string equals " + restored);
    }
}
