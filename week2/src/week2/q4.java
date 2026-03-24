package week2;

import java.util.Scanner;

public class q4{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age of person 1: ");
        int p1 = sc.nextInt();
        System.out.print("Enter age of person 2: ");
        int p2 = sc.nextInt();
        System.out.print("Enter age of person 3: ");
        int p3 = sc.nextInt();

        int oldest = Math.max(p1, Math.max(p2, p3));
        int youngest = Math.min(p1, Math.min(p2, p3));

        System.out.println("Oldest: " + oldest);
        System.out.println("Youngest: " + youngest);
    }
}
