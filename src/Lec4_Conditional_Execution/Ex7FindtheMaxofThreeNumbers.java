package Lec4_Conditional_Execution;

import java.util.Scanner;

public class Ex7FindtheMaxofThreeNumbers {

    public static int FindMaxofThreeNumber (int a, int b, int c){
    if (a > b && a > c) {
            return a;
        } else if (b > a && b > c) {
            return b;
        } else if (c > a && c > b) {
            return c;
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three integers: ");
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        System.out.println("The largest number is " + FindMaxofThreeNumber(a, b, c));
    }
}
