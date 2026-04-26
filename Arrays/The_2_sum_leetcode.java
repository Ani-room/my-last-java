package Arrays;

public class The_2_sum_leetcode {

    public int[] twoSum(int[] nums, int target) {
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if((nums[i]+nums[j])==target){
                    return new int[]{i,j};
                }
            }
        } return new int[]{};
    }
    public static void main(String[] args) {
        int arr[]={2,7,11,15};
        int target=9;
        The_2_sum_leetcode obj=new The_2_sum_leetcode();
        int res[]=obj.twoSum(arr, target);
        System.out.println(res[0]+" "+res[1]);
        
    }
}




