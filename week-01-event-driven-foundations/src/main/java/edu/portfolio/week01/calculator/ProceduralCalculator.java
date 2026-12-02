package edu.portfolio.week01.calculator;

import java.util.Scanner;

/** Fixed-order console counterpart. Input prompts proceed linearly under main's control. */
public final class ProceduralCalculator {
    private ProceduralCalculator() { }
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("First number: ");
            double left = Double.parseDouble(input.nextLine().trim());
            System.out.print("Operator (+, -, *, /): ");
            String operator = input.nextLine().trim();
            System.out.print("Second number: ");
            double right = Double.parseDouble(input.nextLine().trim());
            System.out.println("Result: " + CalculatorMath.calculate(left, operator, right));
        } catch (NumberFormatException ex) {
            System.err.println("Please enter valid numeric operands.");
        } catch (IllegalArgumentException | ArithmeticException ex) {
            System.err.println("Calculation error: " + ex.getMessage());
        }
    }
}
