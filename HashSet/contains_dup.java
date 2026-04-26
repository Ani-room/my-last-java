package HashSet;

import java.util.HashSet;

public class contains_dup {
    public static boolean containsDuplicate(int[] nums) {
        HashSet<Integer> n=new HashSet<>();
        for(int idx:nums){
            if(n.contains(idx)){
                return true;
            }
            n.add(idx);
        }
        return false;
    }

    public static void main(String[] args) {
        int nums[]={1,2,3,1};
        if(containsDuplicate(nums)){
            System.out.println("true");
        }
    }
}
