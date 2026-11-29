//Use a loop to calculate sum from 1 to N

public class Exercise6 {
    public static void main(String[] args) {
        int N = 10;
        int sum = 0;
        for (int i = 1; i <= N; i++) {
            sum += i;
        }
        System.out.println("Sum from 1 to " + N + " is: " + sum);
    }
}
