package Lec4_Conditional_Execution;
import java.util.Scanner;
public class Ex10TriangleClassifier {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        System.out.println("Enter the three sides of the triangle: ");
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        if (a + b > c && a + c > b && b + c > a){
            if (a == b && b == c && c==a){
                System.out.println("This is an equilateral triangle");
            } else if (a == b || b == c || a == c){
                System.out.println("This is an isosceles triangle");
            } else {
                System.out.println("This is an scalene triangle");
            }
        } else {
            System.out.println("Invalid Triangle");
        }
    }
}
