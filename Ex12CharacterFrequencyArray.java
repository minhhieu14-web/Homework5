package Lec6_ArrayList;

import java.util.Scanner;

public class Ex12CharacterFrequencyArray {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap mot chuoi van ban (chu thuong): ");
        String text = scanner.nextLine().toLowerCase();
        int[] frequency = new int[26];
        for (char c : text.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                frequency[c - 'a']++;
            }
        }
        System.out.println("Tan suat xuat hien cua cac ky ut:");
        for (int i = 0; i < 26; i++) {
            if (frequency[i] > 0) {
                System.out.println((char) ('a' + i) + ": " + frequency[i]);
            }
        }
    }
}
