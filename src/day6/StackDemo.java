package day6;

import java.util.*;

public class StackDemo {
    static int[] stack = new int[10];
    static int top = -1;
    public static void main(String[] args) {
        push(10); push(20);push(30);
        display();
        System.out.println("Popped is: " + pop()); 
        System.out.println("Top item : " + peek()); 
    display(); }
    public static void push(int value) {
        if (top == stack.length - 1) {
            System.out.println("Stack Overflow");
            return;
        }
        stack[++top] = value;
    }    public static int pop() {
        if (top == -1) {
            System.out.println("Stack Underflow");
            return -1;}
        return stack[top--];
    }    
    public static int peek() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return -1;
        }
        return stack[top];
    }    public static void display() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.println("Stack: " + Arrays.toString(Arrays.copyOfRange(stack, 0, top + 1)));
    }
}
