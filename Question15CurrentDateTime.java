// Question 15: Write a Java program to print current date and time in the specified format.

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Question15CurrentDateTime {
    public static void main(String[] args) {
        LocalDateTime now = LocalDateTime.now(); // Read the date and time from this computer.
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("MMMM d, uuuu", Locale.ENGLISH);
        DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("h:mm a", Locale.ENGLISH);

        System.out.println("Current date and time:");
        System.out.println(now.format(dateFormat));
        System.out.println(now.format(timeFormat).toLowerCase(Locale.ENGLISH));
    }
}
