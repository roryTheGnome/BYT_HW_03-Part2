package main.rorythegnome;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

        Scanner scnn = new Scanner(System.in);

        System.out.println("Hello There!");

        double a = 0;
        double b = 0;
        char op = '+';

        while (true) {
            try {
                System.out.print("Insert a number: ");
                a= scnn.nextDouble();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Dude we need a NUMBER");
                scnn.next();
            }
        }

        while (true) {
            System.out.print("Insert a operation: ");
            String input = scnn.next();
            if (input.matches("[+\\-*/]")) {
                op= input.charAt(0);
                break;
            } else {
                System.out.println("We can only do + - * /");
            }
        }

        while (true) {
            try {
                System.out.print("Insert a number: ");
                b= scnn.nextDouble();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Dude we need a NUMBER");
                scnn.next();
            }
        }

        System.out.println(calc(a,op,b));
    }

    public static double calc(double a, char c, double b) {
        switch (c) {
            case '+':
                return add(a, b);
            case '-':
                return sub(a, b);
            case '*':
                return mul(a, b);
            case '/':
                return div(a, b);
            default:
                throw new IllegalArgumentException("Invalid operation");
        }
    }

    private static double add(double a, double b) {return a+b;}
    private static double sub(double a, double b) {return a-b;}
    private static double mul(double a, double b) {return a*b;}
    private static double div(double a, double b) {
        if (b==0) {
            throw new ArithmeticException("Division by zero isnt allowed!");
        }
        return a / b;
    }
}
