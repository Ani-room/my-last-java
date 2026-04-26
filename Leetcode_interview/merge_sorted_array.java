package Leetcode_interview;

import java.util.Arrays;

public class merge_sorted_array {
    public static void main(String[] args) {
        int arr[]={1,2,3};
        int arr_2[]={2,5,6};
        int arr_3[]=new int[arr.length+arr_2.length];
        int counter=0;
        for(int i=0;i<arr.length;i++){
            arr_3[counter]=arr[i]; counter++;
        }
        for(int i=0;i<arr_2.length;i++){
            arr_3[counter]=arr_2[i]; counter++;
        }
        
        Arrays.sort(arr_3);
        System.out.println(Arrays.toString(arr_3));
    }
}


/*
 * class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
           for(int i=0,j=n-1;i<nums1.length;i++){
                if(nums1[i]==0){
                    nums1[i]=nums2[j]; j--;
                }
           }
           Arrays.sort(nums1);
    }
}
 */