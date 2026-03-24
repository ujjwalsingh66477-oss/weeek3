package week2;

import java.util.Scanner;

public class q7{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num % 2 == 0) {
            System.out.println(num + " is Even.");
            if (num % 4 == 0) {
                System.out.println("It is divisible by 4.");
            } else {
                System.out.println("It is not divisible by 4.");
            }
        } else {
            System.out.println(num + " is Odd.");
            if (num % 7 == 0) {
                System.out.println("It is divisible by 7.");
            } else {
                System.out.println("It is not divisible by 7.");
            }
        }
    }
}
