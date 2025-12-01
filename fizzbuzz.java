import java.util.Scanner;

public class fizzbuzz {
    public static void main(String[] args) {
        // Get the number from the user
        Scanner scan = new Scanner(System.in);
        // Enter any number
        System.out.println("Enter the number ");
        int number = scan.nextInt();
        // numbers of fizz and buzz
        final int fizz = 5;
        final int buzz = 3;
        // If the number is get divisible by 3 buzz
        if (number % fizz == 0 && number % buzz == 0) {
            System.out.println("FizzBuzz");

        } else if (number % buzz == 0) {
            System.out.println("Buzz");
        } else if (number % fizz == 0) {
            System.out.println("Fizz");

        } else {
            System.out.println(number);
        }
        // switch (number) {
        //     case (number % fizz == 0):
                
        //         break;
        
        //     default:
        //         break;
        // }
        // If the number is get divisible by 5 fizz
        // If the number is get divisible by 5 and 3 fizzbuzz
        // If the number isn't get divisible by 5 and 3 print the number
    }
}
