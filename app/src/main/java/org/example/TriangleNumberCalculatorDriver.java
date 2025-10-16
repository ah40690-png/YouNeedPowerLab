package org.example;

public class TriangleNumberCalculatorDriver {
    public static void main(String[] args) {
        TriangleNumberCalculator calculator = new TriangleNumberCalculator();

        System.out.println("Triangular Values:");
        System.out.println("T1 = " + calculator.value(1)); 
        System.out.println("T2 = " + calculator.value(2)); 
        System.out.println("T4 = " + calculator.value(4)); 

        System.out.println("\nAddition:");
        System.out.println("T1 + T1 = " + calculator.add(1, 1)); 
        System.out.println("T2 + T3 = " + calculator.add(2, 3)); 
        System.out.println("T4 + T2 = " + calculator.add(4, 2)); 

        System.out.println("\nSubtraction:");
        System.out.println("T1 - T1 = " + calculator.subtract(1, 1)); 
        System.out.println("T2 - T3 = " + calculator.subtract(2, 3)); 
        System.out.println("T4 - T2 = " + calculator.subtract(4, 2)); 
    }
}
