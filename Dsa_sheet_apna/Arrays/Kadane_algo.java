package Dsa_sheet_apna.Arrays;
import java.util.*;
public class Kadane_algo {
    public static int kadane(int[] arr) {
        int currSum=0;
        int maxSum=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            currSum=currSum+arr[i];
            maxSum= Math.max(maxSum,currSum);

            //for additional redirection
            if(currSum<0){
                currSum=0;
            }
        }
        return maxSum;
    }
    public static void main(String[] args) {
         int arr[]={5,4,-1,7,8};
        int res=kadane(arr);
        System.out.println(res);
    }
}
// On o1