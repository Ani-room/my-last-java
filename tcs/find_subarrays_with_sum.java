package tcs;

import java.util.Arrays;

public class find_subarrays_with_sum {
    public static void call(int[] arr,int t) {
        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=i;j<arr.length;j++){
                sum=sum+arr[j];
                if(sum==t){
                       int[] subarray = Arrays.copyOfRange(arr, i, j + 1);  // ✅ extract subarray
                       System.out.println(Arrays.toString(subarray));       // ✅ print subarray      
                }
            }
        }
    }
    public static void main(String[] args) {
        int[] arr={3,4,-7,1,3,3,1,-4};
        int t=7;
        call(arr, t);
    }
}
