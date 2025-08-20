package Lec4_Conditional_Execution;

public class Example1 {

    public static void main(String[] args) {
        int x = 42;
        int y = 17;
        int z = 25;
        
        System.out.println((y < z) && (y <= z));
        System.out.println((x % 2 == y % 2) || (x % 2 == z % 2));
        System.out.println((x <= y + z) && (x >= y + z));
        System.out.println(!(x < y && x < z));
        System.out.println(((x + y) % 2 == 0) || !((z - y) % 2 == 0));
        
        
        if ((y < z) && (y <= z)) {
            System.out.println("1. True");
        } else {
            System.out.println("1. False");
        }
        if ((x % 2 == y % 2) || (x % 2 == z % 2)) {
            System.out.println("2. True");
        } else {
            System.out.println("2. False");
        }
        if ((x <= y + z) && (x >= y + z)) {
            System.out.println("3. True");
        } else {
            System.out.println("3. False");
        }
        if (!(x < y && x < z)) {
            System.out.println("4. True");
        } else {
            System.out.println("4. False");
        }
        if (((x + y) % 2 == 0) || !((z - y) % 2 == 0)) {
            System.out.println("5. True");
        } else {
            System.out.println("5. False");
        }
    }
}
