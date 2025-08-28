package Lec6_ArrayList;

import java.util.ArrayList;
import java.util.Arrays;

public class Ex14RemovingElementsfromanArrayListduringIteration {

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(10, 60, 25, 80, 5, 95));
        System.out.println("Danh sach ban dau: " + numbers);
        for (int i = numbers.size() - 1; i >= 0; i--) {
            if (numbers.get(i) > 50) {
                numbers.remove(i);
            }
        }
        System.out.println("Danh sach sau khi xoa cac phan tu > 50: " + numbers);
    }
}
