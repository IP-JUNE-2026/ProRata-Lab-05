import java.util.Scanner;

public class IT25102067Lab5Q1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Get three numbers from the user
        System.out.print("Enter the first integer: ");
        int num1 = input.nextInt();

        System.out.print("Enter the second integer: ");
        int num2 = input.nextInt();

        System.out.print("Enter the third integer: ");
        int num3 = input.nextInt();

        // Assume the first number is the smallest
        int smallest = num1;

        // Check the second number is smaller
        if (num2 < smallest) {
            smallest = num2;
        }

        // Check the third number is smaller
        if (num3 < smallest) {
            smallest = num3;
        }

        // Assume the first number is the largest
        int largest = num1;

        // Check the second number is larger
        if (num2 > largest) {
            largest = num2;
        }

        // Check the third number is larger
        if (num3 > largest) {
            largest = num3;
        }

        // Display results
        System.out.println("\nUser entered numbers are : "
                + num1 + " " + num2 + " " + num3);

       
        System.out.println("The Smallest number is: " + smallest);

        
        System.out.println("The Largest number is: " + largest);
    }
}