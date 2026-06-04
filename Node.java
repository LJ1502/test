/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.groupassignment;

/**
 *
 * @author User
 */
public class Node {
    public int digit;
    public Node prev;
    public Node next;

    public Node(int digit) {
        this.digit = digit;
        this.prev = null;
        this.next = null;
    }
}
