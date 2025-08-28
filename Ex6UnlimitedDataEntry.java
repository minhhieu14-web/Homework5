package Lec6_ArrayList;

import java.util.Scanner;
import java.util.ArrayList;

public class Ex6UnlimitedDataEntry {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> number = new ArrayList<>();
        int sum = 0;
        System.out.print("Enter interger (enter -1 to stop): ");
        while (true) {
            int num = sc.nextInt();
            if (num == -1) {
                break;
            }
            number.add(num);
            sum += num;
        }
        System.out.println("Number enter: " + number + ", The sum is: " + sum);
    }
}
