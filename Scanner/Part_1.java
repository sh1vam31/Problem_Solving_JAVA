import java.util.Scanner;

public class Part_1{
    public static void main(String[] args) {

        // .nextInt() ---> takes an integer and jab isko scanner buffer mai space ya new line character milta hai tab wo input lena band kar deta hai

        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter a number: ");
        // int a = sc.nextInt();
        // System.out.println("Entar one more number");
        // int b = sc.nextInt();
        // System.out.println("The sum of these numbers is: " + (a + b));



       // .next()  ---> takes only one word input and ye bhi space orr new line charecter par input lena band kar deta hai
       // .nextLine() ---> takes the whole line as input and also takes space and the new line character(enter key) 

        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter a long String: ");
        // String str = sc.next();
        // System.out.println("Data: " + str);
        // String str1 = sc.next();
        // System.out.println("Data: " + str1);
        // String str2 = sc.next();
        // System.out.println("Data: " + str2);
        // String str3 = sc.nextLine();
        // System.out.println("Data: " + str3);


        /////// IMPORTANT ///////

        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter your Age: ");         // abhi buffer mai sirf age and akk new line character hoga
        // int age = sc.nextInt();         // ye line age ko apne andar le lega but new line character buffer mai hi rahega
        // sc.nextLine();         // abb agar ham ye line nhi likhte hai to jo agla nextLine() hota hai wo age ke baad wale new line character ko le lega orr usko as a input maan lega , isliye hamne ye line likhi hai jisse ki new line character buffer se nikal jaye , orr ham nextLine() se actual input le sake
        // System.out.println("Enter your full name: ");
        // String name = sc.nextLine();    // abhi buffer mai koi bhi new line character nhi hoga to ye line actual input lega
        // System.out.println("Your name is: " + name + " . and you are " + age + " years old.");


        // input as character

        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter a gender: ");
        // char gender = sc.next().charAt(0);   // ye line scanner se ek string lega orr uska first character ko as a character le lega
        // System.out.println("Gender: " + gender);


        // hasNext()  Method 
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your roll number: ");
        if(sc.hasNextInt()){
            int rollNumber = sc.nextInt();
            System.out.println("Your roll number is: " + rollNumber);
        } else {
            System.out.println("You have not entered a valid integer.");
        }






    }
}