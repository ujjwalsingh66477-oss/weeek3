package week2;

import java.util.Scanner;

public class q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Do you have a medical cause? (y/n): ");
        char cause = sc.next().toLowerCase().charAt(0);

        if (cause == 'y') {
            System.out.println("You are not allowed to sit in the exam.");
        } else {
            System.out.println("You can sit in the exam.");
        }
    }
}
