import java.util.Scanner;

public class Solution {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        // Input
        int costPerDozen = sc.nextInt();
        int numberOfDozens = sc.nextInt();
        int discountPercentage = sc.nextInt();

        // Total cost
        int totalCost = costPerDozen * numberOfDozens;

        // Discount amount
        int discount = (totalCost * discountPercentage) / 100;

        // Final amount
        int finalAmount = totalCost - discount;

        // Output
        System.out.println(finalAmount);

        sc.close();
    }
}