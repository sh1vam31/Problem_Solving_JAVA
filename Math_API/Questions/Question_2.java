package Math_API.Questions;
import java.util.Scanner;

public class Question_2 {
    public static void main(String[] args) {
        
        // Question - 2 ---> accpt the principal , rate of interest and time in year  and calculate the compound interest

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the principal amount: ");
        Double principal = sc.nextDouble();
        System.out.println("Enter the rate of interest: ");
        Double rate = sc.nextDouble();
        System.out.println("Enter the time in years: ");
        int time = sc.nextInt();

        double compound_interest = principal * Math.pow(1 + rate/100 , time) - principal;
        System.out.println("The compound interest is: " + compound_interest);
    }
}
