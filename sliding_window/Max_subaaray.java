package sliding_window;

public class Max_subaaray {
    public static int calling(int[] arr,int key) {
        int sum=0;
        for(int i=0;i<key;i++){
            sum=sum+arr[i];
        }


        int currSum=sum;
        int maxSum=sum;
        for(int i=1;i<=arr.length-key;i++){
            currSum=currSum-arr[i-1]+arr[i+key-1];
            maxSum=Math.max(maxSum,currSum);
        }
        return maxSum;
    }
    public static void main(String[] args) {
        int arr[]={100,200,300,400};
        int key=2;
        int res=calling(arr, key);
        System.out.println(res);
    }
}
