package PriorityQueue;

import java.util.*;

public class K_largest {
    public static void calling(int[] arr,int k) {
        PriorityQueue<Integer> n=new PriorityQueue<>(Collections.reverseOrder());
        
        for(int idx: arr){ //to add
            n.add(idx);
        }

        // int i=0;
        // for(int idx:arr){
        //     while(i<k){
        //         System.out.println(n.poll());
        //         i++;
        //     }
        // }
         for (int i = 0; i < k; i++) {
        System.out.println(n.poll()); // Poll k times for top k largest
    }
    }
    public static void main(String[] args) {
        int arr[]={2,10,5,17,7,18,6,4};
        int k=3;
        calling(arr, k);
    }
}

//tc = O(logn) sc= O(n)