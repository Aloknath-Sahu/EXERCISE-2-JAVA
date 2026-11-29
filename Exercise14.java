//Reverse a string using a loop and character access. Do not use StringBuilder.reverse() for this exercise.

public class Exercise14 {
    public static void main(String[] args) {
        String str = "Hello World!";
        String reversed = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }

        System.out.println("Original: " + str);
        System.out.println("Reversed: " + reversed);
    }
}
