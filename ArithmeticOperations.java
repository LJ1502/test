/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.groupassignment;

/**
 *
 * @author User
 */
public class ArithmeticOperations {

    // 1. ADDITION
    public static LargeNumberList add(LargeNumberList num1, LargeNumberList num2) {
        LargeNumberList result = new LargeNumberList();
        Node p1 = num1.tail;
        Node p2 = num2.tail;
        int carry = 0;

        while (p1 != null || p2 != null || carry > 0) {
            int sum = carry;
            if (p1 != null) { sum += p1.digit; p1 = p1.prev; }
            if (p2 != null) { sum += p2.digit; p2 = p2.prev; }
            carry = sum / 10;
            result.prepend(sum % 10);
        }
        return result;
    }

    // 2. SUBTRACTION (Assumes num1 >= num2)
    public static LargeNumberList subtract(LargeNumberList num1, LargeNumberList num2) {
        LargeNumberList result = new LargeNumberList();
        Node p1 = num1.tail;
        Node p2 = num2.tail;
        int borrow = 0;

        while (p1 != null) {
            int digit1 = p1.digit;
            int digit2 = (p2 != null) ? p2.digit : 0;

            int diff = digit1 - digit2 - borrow;
            if (diff < 0) {
                diff += 10;
                borrow = 1;
            } else {
                borrow = 0;
            }

            result.prepend(diff);
            p1 = p1.prev;
            if (p2 != null) p2 = p2.prev;
        }
        result.removeLeadingZeros();
        return result;
    }

    // 3. MULTIPLICATION
    public static LargeNumberList multiply(LargeNumberList num1, LargeNumberList num2) {
        LargeNumberList totalSum = new LargeNumberList();
        totalSum.append(0);

        if (num1.isZero() || num2.isZero()) return totalSum;

        Node p2 = num2.tail;
        int position = 0;

        while (p2 != null) {
            LargeNumberList currentProduct = new LargeNumberList();
            Node p1 = num1.tail;
            int carry = 0;

            while (p1 != null || carry > 0) {
                int prod = carry;
                if (p1 != null) {
                    prod += p1.digit * p2.digit;
                    p1 = p1.prev;
                }
                carry = prod / 10;
                currentProduct.prepend(prod % 10);
            }

            // Append shift zeros based on decimal position placement
            for (int i = 0; i < position; i++) {
                currentProduct.append(0);
            }

            totalSum = add(totalSum, currentProduct);
            p2 = p2.prev;
            position++;
        }
        totalSum.removeLeadingZeros();
        return totalSum;
    }

    // 4. DIVISION
    public static void divide(LargeNumberList dividend, LargeNumberList divisor, int decimalPlaces) {
        if (divisor.isZero()) {
            System.out.println("Error: Division by zero");
            return;
        }

        LargeNumberList rem = new LargeNumberList();
        LargeNumberList quotient = new LargeNumberList();
        Node current = dividend.head;

        // Step 1: Compute Integer Quotient
        while (current != null) {
            rem.append(current.digit);
            rem.removeLeadingZeros();

            int count = 0;
            while (rem.compareTo(divisor) >= 0) {
                rem = subtract(rem, divisor);
                count++;
            }
            quotient.append(count);
            current = current.next;
        }
        quotient.removeLeadingZeros();
        quotient.display();

        // Step 2: Compute Decimals/Fractions
        rem.removeLeadingZeros();
        if (!rem.isZero() && decimalPlaces > 0) {
            System.out.print(".");
            int places = 0;
            
            while (!rem.isZero() && places < decimalPlaces) {
                rem.append(0);
                rem.removeLeadingZeros();
                
                int count = 0;
                while (rem.compareTo(divisor) >= 0) {
                    rem = subtract(rem, divisor);
                    count++;
                }
                System.out.print(count);
                places++;
            }
        }
        System.out.println();
    }
}
