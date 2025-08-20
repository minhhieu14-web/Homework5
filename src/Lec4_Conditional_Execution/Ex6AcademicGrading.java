
package Lec4_Conditional_Execution;

import java.util.Scanner;

public class Ex6AcademicGrading {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an average score: ");
        float point = sc.nextFloat();
        if (point >= 9.0 && point <= 10) {
            System.out.println("Excellent.");
        } else if (point >= 8.0 && point <= 8.9) {
            System.out.println("Good.");
        } else if (point >= 6.5 && point <= 7.9) {
            System.out.println("Fair.");
        } else if (point >= 5.0 && point <= 6.4) {
            System.out.println("Average.");
        } else if (point < 5.0) {
            System.out.println("Fail.");
        } else {
            System.out.println("N/A.");
        }
    }
}
