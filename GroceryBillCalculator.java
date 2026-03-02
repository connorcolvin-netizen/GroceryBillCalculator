import java.util.Scanner;

public class GroceryBillCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Step 1: Get and validate coupon percentage
        System.out.print("Enter coupon amount as decimal (e.g., 0.10 for 10%): ");
        double coupon = scanner.nextDouble();
        
        if (coupon <= 0 || coupon > 1.0) {
            coupon = 0.10;
            System.out.println("Invalid coupon value. Using default 10% discount.");
        }
        
        // Step 2: Get 4 weekly grocery bills
        double total = 0.0;
        for (int i = 1; i <= 4; i++) {
            System.out.print("Enter Week " + i + " grocery bill: $");
            double bill = scanner.nextDouble();
            total += bill;
        }
        
        // Step 3: Calculate averages
        double monthlyTotalNoCoupon = total;
        double weeklyAvgNoCoupon = total / 4;
        
        double monthlyTotalWithCoupon = total * (1 - coupon);
        double weeklyAvgWithCoupon = monthlyTotalWithCoupon / 4;
        
        // Step 4: Display results
        System.out.println("\n=== Grocery Bill Summary (Family of 4) ===");
        System.out.printf("Monthly Total (no coupon):    $%.2f%n", monthlyTotalNoCoupon);
        System.out.printf("Weekly Average (no coupon):   $%.2f%n", weeklyAvgNoCoupon);
        System.out.println("---------------------------------------");
        System.out.printf("Monthly Total (with %.0f%% coupon): $%.2f%n", coupon * 100, monthlyTotalWithCoupon);
        System.out.printf("Weekly Average (with coupon): $%.2f%n", weeklyAvgWithCoupon);
        
        scanner.close();
    }
}