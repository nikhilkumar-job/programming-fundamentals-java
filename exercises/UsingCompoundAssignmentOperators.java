import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input
        int initialAmount = sc.nextInt();
        int addition = sc.nextInt();
        int subtraction = sc.nextInt();

        // Apply compound assignment operators
        initialAmount += addition;
        initialAmount -= subtraction;

        // Output final amount
        System.out.println(initialAmount);

        sc.close();
    }
}