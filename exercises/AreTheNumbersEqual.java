import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {

        // Take help of Scanner to take input
        Scanner sc = new Scanner(System.in);

        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        // Use logical operator
        boolean result = (num1 == num2);

        // Print the result
        System.out.println(result);

        sc.close();
    }
}