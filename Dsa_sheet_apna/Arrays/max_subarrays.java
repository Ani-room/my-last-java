package Dsa_sheet_apna.Arrays;

public class max_subarrays {
    public static int maximum_array(int arr[]) {
        int max=0;

        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                int sum=0;
                for(int k=i;k<=j;k++){
                    sum=sum+arr[k];
                }
                if(sum>max){
                    max=sum;
                }
            }
        } return max;
    } 
    public static void main(String[] args) {
        int arr[]={5,4,-1,7,8};
        int res=maximum_array(arr);
        System.out.println(res);
    }
}
