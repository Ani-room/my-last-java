package HashMap;
import java.util.*;
//repeated numbers print one of them 
public class Hasmap_p1 {
    public static void main(String[] args) {
        int arr[]= {1,3,2,1,4,1};
        HashMap<Integer,Integer> map = new HashMap<>();


        //insert elements into the map
		for(int key: arr){
			if(!map.containsKey(key)){
				map.put(key,1);
			}
			else{
				map.put(key, map.get(key)+1);
			}
		}
		System.out.println(map.entrySet());  //print all value to visualize

		int maxcount=0;
		int maxFreqNumber=0;

	    for(var e : map.entrySet()){
			if(e.getValue() > maxcount){ 
				maxcount= e.getValue();
				maxFreqNumber=e.getKey();
			}
		}

		System.out.println(maxFreqNumber);

    }
}

//tc = o(n)








/*
 * public class Main
{
	public static void main(String[] args) {
		int arr[]={1,3,2,1,4,1};
		int max=0;
		int result=0;
		for(int i=0;i<arr.length;i++){
		    int count=0;
		    for(int j=i;j<arr.length;j++){
		        if(arr[i]==arr[j]){
		            count++;
		        }
		    }
		    if(count>max){
		        max=count;
		        result=arr[i];
		    }
		}
		
		System.out.print(result);
	}
}
 */