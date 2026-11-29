//Give a String, print is length, uppercase version, lowercase version, and whether it contains the word "Java".

public class Exercise12 {
    public static void main(String[] args) {
        String str = "I love Java programming.";
        System.out.println("Length: " + str.length());
        System.out.println("Uppercase: " + str.toUpperCase());
        System.out.println("Lowercase: " + str.toLowerCase());
        System.out.println("Contains 'Java': " + str.contains("Java"));
    }
}
