package Lec4_Conditional_Execution;

import java.util.Scanner;

public class Ex11QuadraticEquationSolver {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a: ");
        double a = sc.nextDouble();
        System.out.print("Enter b: ");
        double b = sc.nextDouble();
        System.out.print("Enter c: ");
        double c = sc.nextDouble();
        if (a == 0) {
            System.out.println("This is a linear equation.");
            double x = -c / b;
            System.out.println(" The equation has one root: x =" + x);
        } else {
            double delta = b * b - 4 * a * c;
            if (delta < 0) {
                System.out.println("The equation has no real roots.");
            } else if (delta == 0) {
                double x = -b / 2 * a;
                System.out.println("The equation has a double root x₁ = x₂ = " + x);
            } else {
                double x1 = (-b + Math.sqrt(delta)) / 2 * a;
                double x2 = (-b - Math.sqrt(delta)) / 2 * a;
                System.out.println("The equation has two distinct real roots: x1 = " + x1 + " and x2 = " + x2);

            }
        }
    }
}
