//Calculate the factorial of a non - negative integer using a loop. Treat 0! as 1.

public class Exercise7 {
    public static void main(String[] args) {
        int num = 7; 
        long factorial = 1;

        for (int i = 1; i <= num; i++) {
            factorial *= i;
        }

        System.out.println("Factorial of " + num + " is: " + factorial);

        
    }
}
