//Remove vowels from string

public class Exercise2 {
    public static void main(String[] args) {
        String name = "Alok";
        for (int i = 0; i < name.length(); i++) {
            char ch = name.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I'
                    || ch == 'O' || ch == 'U') {
                continue;
            }
            System.out.print(ch);
        }
    }
}
