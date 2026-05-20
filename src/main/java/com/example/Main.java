package com.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Java Sample App");
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.println("Hello, " + name + "!");
        
        int result = calculate(15, 25);
        System.out.println("15 + 25 = " + result);
        
        scanner.close();
    }
    
    public static int calculate(int a, int b) {
        return a + b;
    }
}
