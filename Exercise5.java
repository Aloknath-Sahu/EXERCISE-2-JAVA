//Create menu with option 1-4 for addition,subtraction,multiplication and division use switch to perform selected

public class Exercise5 {
    public static void main(String[] args) {
        int menu = 2;

        switch (menu) {
            case 1:
                System.out.println("Addition Opeartion");
                break;
            case 2:
                System.out.println("Subtraction Opeartion");
                break;
            case 3:
                System.out.println("Multiplication Opeartion");
                break;
            case 4:
                System.out.println("Divison Opeartion");
                break;
        
            default:
                System.out.println("Invalid Operation");
                break;
        }
        
    }
}
