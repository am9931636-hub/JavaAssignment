package javaAssignment;

public class NumberAnalyzer {
    public static void printNumbersDescending() {
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }
    }

    public static void printEvenOrOdd() {
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                System.out.println(i + "->Even");
            } else {
                System.out.println(i + "->Odd");
            }
        }
    }

    public static String checkNumberType(int number) {
        if (number > 0) {
            return "positive";
        } else if (number < 0) {
            return "Negative";
        } else {
            return "Zero";
        }
    }
    public static int calculateSum(int number1, int number2) {
        return number1 + number2;
    }
}



