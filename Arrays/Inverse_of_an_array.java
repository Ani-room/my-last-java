package Arrays;
import java.util.*;
public class Inverse_of_an_array {
    public static void inverse(int[] arr) {
        int inv[] = new int[arr.length];
        for(int i=0;i<arr.length;i++){
            inv[arr[i]] = i;
        }
        System.out.println(Arrays.toString(inv));
    }
    public static void main(String[] args) {
        int arr[]={3,4,1,2,0};
        inverse(arr);
    }
}
//tc ans sc= o(n)