package Lec6_ArrayList;

import java.util.Arrays;

public class Ex9SwapTwoElementsinanArray {

    public static void swap(int[] arr, int index1, int index2) {

        if (index1 < 0 || index1 >= arr.length || index2 < 0 || index2 >= arr.length) {
            System.out.println("Chi so khong hop le.");
            return;
        }
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30};
        System.out.println("Mang ban dau: " + Arrays.toString(numbers));
        swap(numbers, 0, 2);
        System.out.println("Mang sau khi hoan doi vi tri 0 va 2: " + Arrays.toString(numbers));
    }
}
