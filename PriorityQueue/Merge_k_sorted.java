package PriorityQueue;

import java.util.HashSet;
import java.util.PriorityQueue;

public class Merge_k_sorted {
    public static void calling(int[] arr,int[] arr_2) {
        HashSet<Integer> n=new HashSet<>();
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int idx: arr){
            n.add(idx);
        }
        for(int idx: arr_2){
            n.add(idx);
        }
        // for(int idx : n){
        //     System.out.print(idx+" ");
        // }
        for(int idx: n){
            pq.add(idx);
        }
        for(int idx: n){
            System.out.print(pq.poll()+" ");
        }
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,4,5};
        int arr_2[]={1,2,7,8,10,2,4};
        calling(arr, arr_2);
    }
}

//Time Complexity: O(n + m + k log k)

//Space Complexity: O(k), where k is unique elements count