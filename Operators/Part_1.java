package Operators;
public class Part_1 {
    public static void main(String[] args) {

        // // unitary operators ----> Need only one operand  
        // int a = 42;
        // System.out.println(++a);   // + ---> positive sign

        // // Binary operators ----> Need two operands
        // int b = 10;
        // System.out.println(a * b);   // + ---> addition operator


        // Arithmetic Operators  ---> + , - , * , / , %
        // int a = 20;
        // int b = 7;
        // System.out.println("a + b = " + (a + b));
        // System.out.println("a - b = " + (a - b));
        // System.out.println("a * b = " + (a * b));
        // // / / --> division operator ---> gives the quotient after division , int / int = int
        // System.out.println("a / b = " + (a / b));
        // // % --> modulus operator ---> gives the remainder after division
        // System.out.println("a % b = " + (a % b));


        // increment and decrement operators ---> ++ , --  , they both apply on variables only  45++ is invalid  a++ is valid
        // a++ ;   post increment
        // a-- ;   post decrement
        // ++b ;   pre increment
        // --b ;   pre decrement

        int s = -2;
        int v  = 3;
        int c  =( s-- ) - ( --v ) + ( ++v ) - ( --s ) + s++/5;
        System.out.println("The value of c is: " + c);
         
        char c1 = 'a';
        System.out.println(c1++);
        System.out.println(c1);

        char c2 = 'a';
        System.out.println(c2++ + c2);    // 195


        // Digint Seperation 
        int num = 123456;
        int a5 = num % 10;         // 6
        System.out.println(a5);
        num = num / 10;     // 12345
        int b5 = num % 10;         // 5
        System.out.println(b5);
        num = num / 10;     // 1234


        // Relational Operators  --->  == , != , > , < , >= , <=

        // Logical Operator --->  && , || , !

        // Shorthend Assignment Operators  --->  += , -= , *= , /= , %=
        int l = 10;
        l += 5;   // l = l + 5
        System.out.println(l);    // 15









    }
}
