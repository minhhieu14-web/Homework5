package Lec6_ArrayList;

import java.util.ArrayList;

public class Ex5FilterEvenNumbers {

    public static ArrayList<Integer> filterEven(int[] numbers) {
        ArrayList<Integer> evenNumbers = new ArrayList<>();
        for (int number : numbers) {
            if (number % 2 == 0) {
                evenNumbers.add(number);
            }
        }
        return evenNumbers;
    }

    public static void main(String[] args) {
        int[] originalArray = {1, 2, 3, 4, 5, 6, 7, 8};
        ArrayList<Integer> evenList = filterEven(originalArray);
        System.out.println("ArrayList containing: " + evenList);
    }
}
