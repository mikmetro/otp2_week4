package org.example;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.util.logging.Logger;

public class Calculator {
    public static void main(String[] args) {
        Logger log = Logger.getLogger(Calculator.class.getName());
        Scanner sc = new Scanner(System.in, StandardCharsets.UTF_8);
        log.info("Enter the first number");
        int num1 = sc.nextInt();
        log.info("Enter the second number");
        int num2 = sc.nextInt();
        log.info("The result is: " + addValues(num1, num2));
    }

    public static int addValues(int a, int b) {
        return a + b;
    }
    public static int subtractValues(int a, int b) {
        return a - b;
    }
    public static int multiplyValues(int a, int b) { return a * b; }
    public static int divideValues(int a, int b) { return a / b; }

}
