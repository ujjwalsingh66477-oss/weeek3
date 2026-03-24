package week2;

import java.util.Scanner;

public class q9{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of n: ");
        int n = sc.nextInt();
        
        int sum = 0;
        int count = 0;
        int currentEven = 0;
        
        while (count < n) {
            sum += currentEven;
            currentEven += 2;
            count++;
        }
        System.out.println("Sum of first " + n + " even numbers is: " + sum);
    }
}