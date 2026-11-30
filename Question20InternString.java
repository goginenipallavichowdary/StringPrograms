// Question 20: Write a Java program to get the canonical representation of the string object.

public class Question20InternString {
    public static void main(String[] args) {
        String str1 = "Java";
        String str2 = new String(str1); // This makes a separate String object with the same text.
        String str3 = str2.intern(); // Get the shared copy used by the literal "Java".

        // Here == asks whether both variables refer to the same object.
        System.out.println("str1 == str2? " + (str1 == str2));
        System.out.println("str1 == str3? " + (str1 == str3));
    }
}
