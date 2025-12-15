package co.istad.generictype;

import java.util.Scanner;

public class CalculatorMain {


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator<Double, Double> cal = new Calculator<>(12.3, 24.0);

        do {
            System.out.print("Enter operator:( +  -  *  / ) ");
            String op = scanner.nextLine();

            double result = switch (op) {
                case "+" -> cal.getValue1() + cal.getValue2();
                case "-" -> cal.getValue1() - cal.getValue2();
                case "*" -> cal.getValue1() * cal.getValue2();
                case "/" -> cal.getValue1() / cal.getValue2();
                default -> throw new IllegalStateException();
            };

            System.out.println("Result = " + result);
        } while (true);

    }
}
