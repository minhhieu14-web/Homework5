package Lec6_ArrayList;
import java.util.ArrayList;
public class Ex7RemoveDuplicateElements {
    public static ArrayList<Integer>removeDuplicates(ArrayList<Integer> list) {
        ArrayList<Integer> result = new ArrayList<>();
        for(Integer num : list){
            if(!result.contains(num)){
                result.add(num);
            }
        }
        return result;
    }
    public static void main(String[] args) {
        ArrayList<Integer> num= new ArrayList<>();
        num.add(1);
        num.add(3);
        num.add(2);
        num.add(1);
        num.add(4);
        num.add(3);
        num.add(5);
        
        System.out.println("Original list: "+num);
        ArrayList<Integer> uniqueNumbers = removeDuplicates(num);
        System.out.println("List after removing duplicates: "+uniqueNumbers);
    }
}
