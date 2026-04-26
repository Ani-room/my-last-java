package HashMap;

import java.util.HashMap;

public class Highest_freq {
    public static int Count_frequency(String str) {
        HashMap<Character,Integer> map= new HashMap<>();
        
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(map.containsKey(ch)){
                int oldValue=map.get(ch);
                int newValue= oldValue+1;
                map.put(ch, newValue);
            }
            else{
                map.put(ch, 1);
            }
        }

        //return hihest max
        int maxFreq=0;
        // int maxKey=0;
        for(char key : map.keySet()){ //O(k)
            if(map.get(key) > maxFreq){
                maxFreq=map.get(key);
                // maxKey=key;
            }
        }
        return maxFreq;
    }
    public static void main(String[] args) {
        String str="abcccabacc";
        int result= Count_frequency(str);
        System.out.println(result);
    }
}
