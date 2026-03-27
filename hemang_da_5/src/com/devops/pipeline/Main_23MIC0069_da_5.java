package com.devops.pipeline;
import java.util.Scanner; 

public class Main_23MIC0069_da_5 {
	public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("--- Student Grade Calculator ---");
        
        
        System.out.print("Enter marks for Subject 1: ");
        int s1 = sc.nextInt();
        System.out.print("Enter marks for Subject 2: ");
        int s2 = sc.nextInt();
        System.out.print("Enter marks for Subject 3: ");
        int s3 = sc.nextInt();
        System.out.print("Enter marks for Subject 4: ");
        int s4 = sc.nextInt();
        System.out.print("Enter marks for Subject 5: ");
        int s5 = sc.nextInt();
        
        // Calculate Total and Average Percentage
        int total = s1 + s2 + s3 + s4 + s5;
        float percentage = total / 5.0f;
        
        // Determine Grade based on Slab
        char grade;
        if (percentage >= 90) {
            grade = 'A';
        } else if (percentage >= 80) {
            grade = 'B';
        } else if (percentage >= 70) {
            grade = 'C';
        } else if (percentage >= 60) {
            grade = 'D';
        } else if (percentage >= 40) {
            grade = 'E';
        } else {
            grade = 'F';
        }
        
        // Display Results
        System.out.println("\nTotal Marks: " + total + "/500");
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Final Grade: " + grade);
        
        sc.close(); // Close scanner to free resources
    }

}