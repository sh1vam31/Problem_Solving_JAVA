import java.util.Scanner;

public class Questions {
    public static void main(String[] args) {
        //  Question - 1 ----->  Take two number as input and swap them

        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter first number: ");
        // int num1 = sc.nextInt();
        // System.out.println("Enter second number: ");
        // int num2 = sc.nextInt();
        // int num3 = num1;
        // num1 = num2;
        // num2 = num3;
        // System.out.println("After swapping, first number is: " + num1);
        // System.out.println("After swapping, second number is: " + num2);




        // Question - 2 ----> Swap two numbers without using third variable
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number: ");
        int num1 = sc.nextInt();
        System.out.println("Enter second number: ");
        int num2 = sc.nextInt();
        num1 = num1 + num2;     
        num2 = num1 - num2;   
        num1 = num1 - num2;   
        System.out.println("After swapping, first number is: " + num1);
        System.out.println("After swapping, second number is: " + num2);
    }
}
