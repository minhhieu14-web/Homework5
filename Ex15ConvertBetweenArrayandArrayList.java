package Lec6_ArrayList;

import java.util.Arrays;
import java.util.ArrayList;

public class Ex15ConvertBetweenArrayandArrayList {

    public static ArrayList<String> arrayToArrayList(String[] arr) {
        ArrayList<String> list = new ArrayList<>();
        for (String item : arr) {
            list.add(item);
        }
        return list;
    }

    public static String[] arrayListToArray(ArrayList<String> list) {

        return list.toArray(new String[0]);
    }

    public static void main(String[] args) {
        String[] namesArray = {"An", "Binh"};
        ArrayList<String> namesList = arrayToArrayList(namesArray);
        System.out.println("ArrayList tu Array: " + namesList);
        ArrayList<String> citiesList = new ArrayList<>(Arrays.asList("Cường", "Dũng"));
        String[] citiesArray = arrayListToArray(citiesList);
        System.out.println("Array tu ArrayList: " + Arrays.toString(citiesArray));
    }
}
