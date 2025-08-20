package Lec4_Conditional_Execution;
import java.util.Scanner;
public class Ex8QuadrantDetermination {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the coordinates of a point: ");
        double x = sc.nextDouble(), y= sc.nextDouble();
        if(x > 0 && y > 0){
            System.out.println("The point is in the 1nd quadrant");
        }else if(x < 0 && y > 0){
            System.out.println("The point is in the 2nd quadrant");
        }else if(x < 0 && y < 0){
            System.out.println("The point is in the 3nd quadrant");
        }else if(x > 0 && y < 0){
            System.out.println("The point is in the 4nd quadrant");
        }else if(x == 0 || y == 0){
            System.out.println("The point is on an axis.");
        }
    }
}
