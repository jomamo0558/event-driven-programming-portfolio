package edu.portfolio.week01.calculator;

/** Small side-effect-free arithmetic core shared by both calculator examples. */
public final class CalculatorMath {
    private CalculatorMath() { }

    public static double calculate(double left, String operator, double right) {
        if (!Double.isFinite(left) || !Double.isFinite(right)) {
            throw new IllegalArgumentException("Operands must be finite numbers");
        }
        double result = switch (operator) {
            case "+" -> left + right;
            case "-" -> left - right;
            case "*" -> left * right;
            case "/" -> {
                if (right == 0.0) throw new ArithmeticException("Cannot divide by zero");
                yield left / right;
            }
            default -> throw new IllegalArgumentException("Unsupported operator: " + operator);
        };
        if (!Double.isFinite(result)) throw new ArithmeticException("Result is outside the supported range");
        return result;
    }
}
