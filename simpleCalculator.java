import java.util.Scanner;
import java.util.InputMismatchException;
/**
 * Simple calculator with manual implementation
 * Features : +, -, *, /, %, power, Square Root, Percentage
 * All mathematical operations implemented manually (without Math Library)
 * Author: Sabeen Wahid
 * Date: 7/25/2026
 */
public class simpleCalculator {
    //FUNCTION TO CALCULATE POWER MANUALLY
    public static double power(double base, double exponent) {
        if (exponent == 0) {
            return 1;
        }// any number to power 0 = 1
        if (exponent == 1) {
            return base;
        }//any number to power 1 = base
        // Fractional exponent check - with negative base and fractional exponent
        if (exponent != (int) exponent) {
            if (base < 0) {
                System.out.println("error: undefined for negative base with fractional exponent");
                return Double.NaN;
            }//Genuinely undefined in real numbers
            //Positive base + fractional exponent
            return Math.pow(base, exponent);
        }//valid case, compute correctly
        if (exponent < 0) {
            return 1 / power(base, -exponent);
        }//shows the negative power and here after converting the exponent sign it will go through the loop and then return back to this point now the result will be one and give the answer(in case of negative exponent)
        double result = 1;
        for (int i = 0; i < exponent; i++) {
            result *= base;
        }
        return result;
    }

    //Method to calculate square root manually(Using newton's method)
    // FUNCTION TO CALCULATE SQUARE ROOT MANUALLY
    public static double squareRoot(double num) {
        if (num < 0) {
            System.out.println("error: number is negative or zero");
            return Double.NaN;
        }
        if (num == 0) {
            return 0;
        }
        double guess = num / 2;//initial guess
        double precision = 0.0001;//accuracy level(keep improving guess until accurate
        while (Math.abs(guess * guess - num) > precision) {
            //if the square root of the guess is the original number than after subtracting form it will become zero if not then it is not the exact  answer here the Math.abs() makes the number positive because if it is a negative one or smaller than the original the loop will not execute
            guess = (guess + num / guess) / 2;
        }// newton's formula(the simple average formula that takes two possibilities, the guess and the num/guess both are opposite ones and their average will be closer to the original one
        return guess;
    }

    // FUNCTION TO CALCULATE PERCENTAGE MANUALLY
    public static double percentage(double num1, double num2) {
        return (num1 * num2) / 100;
    }

    // FUNCTION TO CALCULATE MODULO MANUALLY
    public  static double  modulo(double num1, double num2) {
        if (num2 == 0) {// we can find the modulo with negative numbers
            throw new ArithmeticException("error: cannot calculate modulo of zero, please enter a non-zero number");
        }
        double quotient = num1 / num2;
        //mathematically num1 (or the number of which we want to find modulo) = (Quotient * num2) + remainder
        return (int) (num1 - (quotient) * num2);
    }

    //FUNCTION TO CALCULATE FACTORIAL MANUALLY
    public static double factorial(double num) {
        if (num < 0) {
            System.out.println("error: factorial of a negative number is undefined");
            return Double.NaN;
        }
        if (num != (int) num) {
            System.out.println("Factorial only works for whole numbers ");
            return Double.NaN;
        }
        if (num == 0 || num == 1) {
            return 1;
        }
        double result = 1;
        for (int i = 2; i <= num; i++) {
            result *= i;
        }
        return result;
    }

    // FUNCTION TO PRINT RESULTS OF CALCULATIONS
    public static void printResult(double num1, String operator, double num2, double result) {
        if (Double.isNaN(result)) {
            System.out.println("Result: invalid (see error above)");
        } else {
            System.out.printf("%.3f %s %.3f = %.3f%n", num1, operator, num2, result);
        }
    }// at this stage you can use format specifiers to actally priny the values in an order

    // MAIN METHOD
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean continueCalculating = true;

        while (continueCalculating) {
            try {
                // menu for selecting an operation
                System.out.println(" \nSIMPLE CALCULATOR ");
                System.out.println("1.Addition(+)");
                System.out.println("2.Subtraction(-)");
                System.out.println("3. Multiplication(*)");
                System.out.println("4. Division(/)");
                System.out.println("5. Percentage(%)");
                System.out.println("6. Power(^)");
                System.out.println("7. Square Root(√)");
                System.out.println("8. Modulo(%)");
                System.out.println("9. Factorial(!)");
                System.out.println("10. Exit");
                System.out.print("Enter your choice: ");
                int choice = input.nextInt();
                if (choice == 10) {
                    // to exit the program
                    System.out.println("Thank you for using the calculator! Goodbye! ");
                    continueCalculating = false;
                    continue;
                }
                if (choice == 7) {
                    // specific condition for a single input function
                    System.out.print("Enter number: ");
                    double num1 = input.nextDouble();
                    double result = squareRoot(num1);
                    if (!Double.isNaN(result)) {
                        System.out.printf("√(%.3f) = %.3f%n", num1, result);
                    }
                    continue;
                }
                if (choice == 9) {
                    // specific condition for a single input function
                    System.out.println("Enter number: ");
                    double num1 = input.nextDouble();
                    double result = factorial(num1);
                    if (!Double.isNaN(result)) {
                        System.out.printf("%.0f! = %.0f%n", num1, result);
                    }
                    continue;
                }
                // general user input for all two input functions
                System.out.print("Enter first number: ");
                double num1 = input.nextDouble();
                System.out.print("Enter second number: ");
                double num2 = input.nextDouble();
                double result;
                // switch conditions that are running according to the menu input choices
                switch (choice) {
                    case 1:
                        result = num1 + num2;
                        printResult(num1, "+", num2, result);
                        break;
                    case 2:
                        result = num1 - num2;
                        printResult(num1, "-", num2, result);
                        break;
                    case 3:
                        result = num1 * num2;
                        printResult(num1, "*", num2, result);
                        break;
                    case 4:
                        if (num2 == 0) {
                            System.out.println("Error: cannot divide by zero");
                        } else {
                            result = num1 / num2;
                            printResult(num1, "/", num2, result);
                        }
                        break;
                    case 5:
                        result = percentage(num1, num2);
                        System.out.printf("%.3f percent of %.3f = %.3f%n", num2, num1, result);
                        break;
                    case 6:
                        result = power(num1, num2);
                        if (!Double.isNaN(result)) {
                            printResult(num1, "^", num2, result);
                        }
                        break;
                    case 8:
                        try {
                            // specific try-catch exception handling for arithmetic errors in modulo function
                            result = modulo(num1, num2);
                            printResult(num1, "%", num2, result);
                        } catch (ArithmeticException e) {
                            System.out.println("error: " + e.getMessage());
                        }
                        break;
                    default:
                        System.out.println("error : invalid choice please select between 1-10");
                }
            }
            // a general catch exception for an invalid input
            catch (InputMismatchException e) {
                System.out.println("Invalid input");
                input.nextLine();
            }
        }
        input.close();
    }
}







