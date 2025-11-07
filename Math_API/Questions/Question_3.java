package Math_API.Questions;

public class Question_3 {
    public static void main(String[] args) {
        
        // Question -3 ---> Area of a Triangle calculate the area using Heron's formula
        double a = 5.0;
        double b = 6.0;
        double c = 7.0;

        double s = (a + b + c) / 2;
        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
        System.out.println("The area of the triangle is: " + area);


        // Question -4 ---> Calculate the surface area of a sphere
        double radius = 7.0;
        double area1  = 4 * Math.PI * Math.pow(radius , 2);
        System.out.println("The surface area of the sphere is: " + area1);


        // Question -5 ---> Calculate the circumference and area of a circle
        double r = 5.0;
        double circumference = 2 * Math.PI * r;
        double area2 = Math.PI * Math.pow(r , 2);
        System.out.println("The circumference of the circle is: " + circumference);
        System.out.println("The area of the circle is: " + area2);

    }
    
}   
