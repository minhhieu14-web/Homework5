package Lec6_ArrayList;

import java.util.Scanner;

public class Ex3CountOccurrences {

    public static void main(String[] args) {
        int[] numbers = {2, 5, 6, 5, 2, 5, 8};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number you want to find: ");
        int x = sc.nextInt();
        int count = 0;
        for (int number : numbers) {
            if (number == x) {
                count++;
            }
        }
        System.out.println("The number " + x + " appears " + count + " times.");
    }
}
