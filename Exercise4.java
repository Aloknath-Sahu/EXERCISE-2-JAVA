//Given marks 0 to 100, print a grade using an else-if ladder. Define and document your grade ranges

public class Exercise4 {
    public static void main(String[] args) {
        for (int i = 0; i <= 100; i++) {

            if (i < 26) {
                System.out.println("Grade D");
            }
            else if (i < 51) {
                System.out.println("Grade C");
            }
            else if (i < 76) {
                System.out.println("Grade B");
            }
            else if (i < 101) {
                System.out.println("Grade A");
            }
        }
    }
}
