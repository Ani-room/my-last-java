package Arrays.sorting;

import java.util.*;

public class bubble {
    public static void main(String[] args) {
        int arr[] = { 7, 4, 5, 9, 8, 3, 2 };
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] < arr[j + 1]) { // descending
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        System.out.println(Arrays.toString(arr));
    }
}
