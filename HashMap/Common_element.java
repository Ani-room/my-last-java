package HashMap;

import java.util.HashMap;

public class Common_element {
    public static void counting(int[] arr,int[] arr_2) {
        HashMap<Integer,Integer> map=new HashMap<>();
        
        for(int key : arr){
            if(map.containsKey(key)){
                int oldValue= map.get(key);
                int newValue= oldValue+1;
                map.put(key, newValue);
            }else{
                map.put(key , 1);
            }
        }

        for(int key : arr_2){
            if(map.containsKey(key)){
                System.out.println(key);
                map.remove(key);
            }
        }
    }
    public static void main(String[] args) {
        int arr[]={1,1,2,2,2,3,5};
        int arr_2[]={1,1,1,2,2,4,5};
        counting(arr, arr_2); 
    }
}
