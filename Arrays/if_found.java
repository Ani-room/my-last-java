package Arrays;

public class if_found {
    public static int found(int a[],int find) {
        for(int i=0;i<a.length;i++){
            if(find==a[i]){
                return i;
            }
        }
        return -1;
    }   
    public static void main(String[] args) {
        int a[]={1,2,3,4,5,7};
        int find=5;

        int index = found(a, find);
System.out.println("Element found at index: " + index);

//optional
if (index == -1) {
    System.out.println("Element not found.");
} else {
    System.out.println("Element found at index: " + index);
}


} 
}

/*
 * class Solution {
    public int search(int[] nums, int target) {
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] == target) return i;
        }
        return -1;
    }
}
 */
