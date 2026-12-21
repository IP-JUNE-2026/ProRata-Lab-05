import java.util.Scanner;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class IT26102734Lab5Q3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter start date (yyyy-MM-dd): ");
        String start = input.nextLine();

        System.out.print("Enter end date (yyyy-MM-dd): ");
        String end = input.nextLine();

        try {
            LocalDate startDate = LocalDate.parse(start);
            LocalDate endDate = LocalDate.parse(end);

            if (!endDate.isAfter(startDate)) {
                System.out.println("End date must be after start date");
            } else {
                long days = ChronoUnit.DAYS.between(startDate, endDate);
                double roomCharge = 48000;
                double total = days * roomCharge;
                double discount = 0;

                if (days >= 10) {
                    discount = 0.20;
                } else if (days >= 6) {
                    discount = 0.15;
                } else if (days >= 3) {
                    discount = 0.10;
                }

                double discountAmount = total * discount;
                double finalAmount = total - discountAmount;

                System.out.println("Number of days: " + days);
                System.out.println("Total amount: Rs. " + total);
                System.out.println("Discount: Rs. " + discountAmount);
                System.out.println("Final amount: Rs. " + finalAmount);
            }
        } catch (Exception e) {
            System.out.println("Invalid date format. Use yyyy-MM-dd");
        }
    }
}
