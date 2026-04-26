package Arrays;
//left rotation
import java.util.*;
public class Rotate_an_array_optimised {
    public static void Rotate(int arr[],int key) {
        key=key%arr.length;
        //prothom
  
            reverse(arr, 0 , key-1);
        
        //last part
       
            reverse(arr, key , arr.length-1);
        
        //eksathe
        
            reverse(arr, 0 , arr.length-1);
        
    }

    public static void reverse(int arr[] , int i , int j) {

        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            i++; 
            j--;
        }
    }
    public static void main(String[] args) {
        int arr[]={10,20,30,40,50,60,70,80,90};
        int key=2;
        
        Rotate(arr, key);
        
       System.out.println(Arrays.toString(arr));
    }
}

//right rotation
 //reverse(arr, 0 , arr.length-key-1);
 // reverse(arr, arr.length-key, arr.length-1);
 //  reverse(arr, 0 , arr.length-1);

 //tc = O(n) sc 1







/*
 * package Arrays;

import java.util.*;

public class RotateAnArrayOptimised {
    public static void rotate(int[] arr, int key) {
        int n = arr.length;
        key = key % n;

        // Reverse first part (0 to key-1)
        int start = 0, end = key - 1;
        while (start < end) {
            int temp = arr[start];
            arr[start++] = arr[end];
            arr[end--] = temp;
        }

        // Reverse second part (key to end)
        start = key;
        end = n - 1;
        while (start < end) {
            int temp = arr[start];
            arr[start++] = arr[end];
            arr[end--] = temp;
        }

        // Reverse the whole array
        start = 0;
        end = n - 1;
        while (start < end) {
            int temp = arr[start];
            arr[start++] = arr[end];
            arr[end--] = temp;
        }
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60, 70, 80, 90};
        int key = 2;

        rotate(arr, key);

        System.out.println(Arrays.toString(arr));
    }
}

 */