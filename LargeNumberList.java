/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.groupassignment;

/**
 *
 * @author User
 */
public class LargeNumberList {
    public Node head;
    public Node tail;

    // Append a digit to the end (tail) of the list
    public void append(int digit) {
        Node newNode = new Node(digit);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    // Prepend a digit to the front (head) of the list
    public void prepend(int digit) {
        Node newNode = new Node(digit);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    // Remove unnecessary leading zeros from calculation results
    public void removeLeadingZeros() {
        while (head != null && head.digit == 0 && head != tail) {
            head = head.next;
            head.prev = null;
        }
    }

    // Helper to check if the value stored is exactly 0
    public boolean isZero() {
        return head == null || (head == tail && head.digit == 0);
    }

    // Compares two large numbers: returns 1 if this > other, -1 if this < other, 0 if equal
    public int compareTo(LargeNumberList other) {
        this.removeLeadingZeros();
        other.removeLeadingZeros();

        // Calculate lengths of both lists
        int len1 = 0, len2 = 0;
        Node p1 = this.head;
        while (p1 != null) { len1++; p1 = p1.next; }
        Node p2 = other.head;
        while (p2 != null) { len2++; p2 = p2.next; }

        if (len1 != len2) {
            return len1 > len2 ? 1 : -1;
        }

        // If lengths are equal, compare digit by digit from the head
        p1 = this.head;
        p2 = other.head;
        while (p1 != null && p2 != null) {
            if (p1.digit != p2.digit) {
                return p1.digit > p2.digit ? 1 : -1;
            }
            p1 = p1.next;
            p2 = p2.next;
        }
        return 0;
    }

    // Direct display function for the large number
    public void display() {
        if (head == null) {
            System.out.print("0");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.print(current.digit);
            current = current.next;
        }
    }

    // Factory method to parse a string into a Doubly Linked List
    public static LargeNumberList fromString(String numberStr) {
        LargeNumberList list = new LargeNumberList();
        String sanitized = numberStr.replaceFirst("^0+(?!$)", ""); // Strip structural leading zeros
        for (int i = 0; i < sanitized.length(); i++) {
            int digit = Character.getNumericValue(sanitized.charAt(i));
            list.append(digit);
        }
        return list;
    }
}