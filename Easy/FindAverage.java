/*
 * Problem: Find the average of two numbers
 * Difficulty: Easy
 * Description: Write a program to find the average of two numbers
 */

import java.util.Scanner;

public class FindAverage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Read two numbers
        double n = sc.nextDouble();
        double m = sc.nextDouble();
        
        // Calculate average
        double average = (n + m) / 2.0;
        
        // Print result with 4 decimal places
        System.out.printf("%.4f", average);
        
        sc.close();
    }
}
