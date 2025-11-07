package Math_API.Questions;
import java.util.Scanner;

public class Question_1 {
    public static void main(String[] args) {
        

        // Question 1 accept the length and the bright of a rectangle as boolean and calculate the area and the parameter of the rectangle
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the rectangle: ");
        Double length = sc.nextDouble();
        System.out.println("Enter the breadth of the rectangle: ");
        Double breadth = sc.nextDouble();
        Double area = length * breadth;
        Double perimeter = 2 * (length + breadth);
        System.out.println("The area of the rectangle is: " + area);
        System.out.println("The perimeter of the rectangle is: " + perimeter);

        

    }
}
