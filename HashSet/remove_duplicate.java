package HashSet;
import java.util.*;
public class remove_duplicate {
    public static void set(int arr[]){
        Set<Integer> s = new HashSet<>();
        for(int i: arr){
            s.add(i);
        }
        for(int i:s){
            System.out.println(i);
        }
        
    }
    public static void main(String[] args) {
        int arr[]= {1,1,2,3,2,5,2,2,5,5,2,5,2,5};
        set(arr);
    }
}
