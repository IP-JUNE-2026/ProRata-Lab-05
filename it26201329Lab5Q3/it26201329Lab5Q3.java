import java.util.Scanner;

public class it26201329Lab5Q3 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        final double ROOM_CHARGE = 48000.00;
        final double DISCOUNT_10 = 0.10;
        final double DISCOUNT_20 = 0.20;

        System.out.print("Enter Start Date (1-31): ");
        int startDate = input.nextInt();

        System.out.print("Enter End Date (1-31): ");
        int endDate = input.nextInt();

        // Validate the dates
        if (startDate < 1 || startDate > 31 ||
            endDate < 1 || endDate > 31) {

            System.out.println("Error: Days must be between 1 and 31.");

        } else if (startDate >= endDate) {

            System.out.println(
                "Error: Start Date must be less than End Date"
            );

        } else {

            int days = endDate - startDate;
            double discountRate;

            if (days < 3) {
                discountRate = 0.0;
            } else if (days <= 4) {
                discountRate = DISCOUNT_10;
            } else {
                discountRate = DISCOUNT_20;
            }

            double total = ROOM_CHARGE * days;
            double discount = total * discountRate;
            double amountToPay = total - discount;

            System.out.println(
                "\nRoom Charge Per Day: Rs. " + ROOM_CHARGE
            );
            System.out.println("Number of Days Reserved: " + days);
            System.out.println(
                "Total Amount to be Paid: " + amountToPay
            );
        }

        input.close();
    }
}