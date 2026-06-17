import java.util.Scanner;

public class AddUsingIfElse {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();
        
        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();
        
        int sum;
        
        if (num1 >= 0 && num2 >= 0) {
            sum = num1 + num2;
            System.out.println("Both numbers are positive.");
        } else {
            sum = num1 + num2;
            System.out.println("One or both numbers are negative.");
        }
        
        System.out.println("Sum = " + sum);
        
        sc.close();
    }
}
