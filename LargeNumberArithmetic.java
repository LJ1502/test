/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.groupassignment;

/**
 *
 * @author User
 */
import java.util.Scanner;
public class LargeNumberArithmetic {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Large Number Arithmetic (Doubly Linked List) ---");
        System.out.println("Enter m: ");
        String mStr = scanner.next().trim();
        System.out.println("Enter n: ");
        String nStr = scanner.next().trim();

        // Check if string strings are purely numeric digits
        if (!mStr.matches("\\d+") || !nStr.matches("\\d+")) {
            System.out.println("Error: Numeric digits only!");
            scanner.close();
            return;
        }

        // Convert strings to LargeNumberLists
        LargeNumberList m = LargeNumberList.fromString(mStr);
        LargeNumberList n = LargeNumberList.fromString(nStr);

        System.out.println("\n--- Outputs ---");
        
        // 1. Addition Execution
        System.out.print("addition       = ");
        ArithmeticOperations.add(m, n).display();
        System.out.println();

        // 2. Subtraction Execution
        System.out.print("subtraction    = ");
        if (m.compareTo(n) >= 0) {
            ArithmeticOperations.subtract(m, n).display();
        } else {
            System.out.print("-");
            ArithmeticOperations.subtract(n, m).display();
        }
        System.out.println();

        // 3. Multiplication Execution
        System.out.print("multiplication = ");
        ArithmeticOperations.multiply(m, n).display();
        System.out.println();

        // 4. Division Execution (computes up to 20 decimal points)
        System.out.print("division       = ");
        ArithmeticOperations.divide(m, n, 20);

        scanner.close();
    }
}
