package Lec6_ArrayList;

import java.util.*;

public class Ex2ReverseanArray {

    public static void reverse(int[] numbers) {
        for (int i = 0; i < numbers.length / 2; i++) {
            int temp = numbers[i];
            numbers[i] = numbers[numbers.length - 1 - i];
            numbers[numbers.length - 1 - i] = temp;
        }
    }

    public static void main(String[] args) {
        int[] array = {11, 42, -5, 27, 0, 89};
        System.out.println("Initial array: " + Arrays.toString(array));

        reverse(array);

        System.out.println("Array after reversal: " + Arrays.toString(array));
    }
}
