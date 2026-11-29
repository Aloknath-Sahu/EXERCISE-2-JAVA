//Find and print the largest and smallest elements in an integer array

public class Exercise10 {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
        int largest = numbers[0];
        int smallest = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > largest) {
                largest = numbers[i];
            }
            if (numbers[i] < smallest) {
                smallest = numbers[i];
            }
        }

        System.out.println("Largest element: " + largest);
        System.out.println("Smallest element: " + smallest);
    }
}
