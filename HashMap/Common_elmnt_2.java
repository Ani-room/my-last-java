package HashMap;

import java.util.HashMap;

public class Common_elmnt_2 {
    public static void elemnt(int arr[],int arr_2[]) {
        HashMap<Integer,Integer> map=new HashMap<>();
        
        for(int key : arr){
            if(map.containsKey(key)){
                int oldValue= map.get(key);
                int newValue= oldValue+1;
                map.put(key,newValue);
            }
            else{
                map.put(key,1);
            }
        }

        for(int key : arr_2){
            if(map.containsKey(key) && map.get(key)>0){
                System.out.println(key);
                int oldValue=map.get(key);
                int newValue=oldValue-1;
                map.put(key,newValue); 
            }
        }
    }
    public static void main(String[] args) {
        int arr[]={1,1,2,2,2,3,5};
        int arr_2[]={1,1,1,2,2,4,5};
        elemnt(arr, arr_2);
    }
}
