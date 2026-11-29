package org.example;

import javaAssignment.NumberAnalyzer;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Scanner input = new Scanner(System.in);
        int choice;
        do {
            System.out.println("===============");
            System.out.println("NumberAnalyzer Menu");
            System.out.println("===============");
            System.out.println("1 - print Number 10 to 1");
            System.out.println("2 - print Even/Odd Report");
            System.out.println("3 - Check Number Type");
            System.out.println("4 - Calculate Sum Between Tow Number");
            System.out.println("5 - Exit");
            System.out.println("===============");
            System.out.println("Enter your choice: ");
            choice = input.nextInt();
            switch (choice) {
                case 1:
                    NumberAnalyzer.printNumbersDescending();
                    break;
                case 2:
                    NumberAnalyzer.printEvenOrOdd();
                    break;
                case 3:
                    System.out.print("Enter aNumber: ");
                    int number = input.nextInt();
                    System.out.println(NumberAnalyzer.checkNumberType(number));
                    break;
                case 4:
                    System.out.print("Enter first number: ");
                    int number1 = input.nextInt();
                    System.out.print("Enter second number: ");
                    int number2 = input.nextInt();
                    int result = NumberAnalyzer.calculateSum(number1, number2);
                    System.out.println("Sum = " + result);
                    break;
                case 5:
                    System.out.println("Thank you for using Number Analayzer.");
                    break;
                default:
                    System.out.println("Invalid Choice");
            }
        } while (choice != 5);
        input.close();
    }
        }


     //   NumberAnalyzer .printNumbersDescending();
       // NumberAnalyzer .printEvenOrOdd();
        //System.out.println(NumberAnalyzer.checkNumberType(5));
      //  System.out.println(NumberAnalyzer.checkNumberType(-2));
     //   System.out.println(NumberAnalyzer.checkNumberType(0));
      //  System.out.println(NumberAnalyzer.calculateSum(10,20));

