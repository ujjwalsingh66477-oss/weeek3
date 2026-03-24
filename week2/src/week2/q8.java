package week2;

import java.util.Scanner;

public class q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter marks for 5 subjects:");
        System.out.print("Physics: "); double p = sc.nextDouble();
        System.out.print("Chemistry: "); double c = sc.nextDouble();
        System.out.print("Biology: "); double b = sc.nextDouble();
        System.out.print("Mathematics: "); double m = sc.nextDouble();
        System.out.print("Computer: "); double comp = sc.nextDouble();
        
        double total = p + c + b + m + comp;
        double percentage = (total / 500) * 100;
        
        System.out.println("Percentage: " + percentage + "%");
        
        if (percentage >= 90) System.out.println("Grade A");
        else if (percentage >= 80) System.out.println("Grade B");
        else if (percentage >= 70) System.out.println("Grade C");
        else if (percentage >= 60) System.out.println("Grade D");
        else if (percentage >= 40) System.out.println("Grade E");
        else System.out.println("Grade F");
    }
}