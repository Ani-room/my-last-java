package Arrays.kadane;

public class Best_time_to_buy_stock {
    public static void main(String[] args) {
        int arr[]={7,1,5,3,6,4};
        int max_profit=0;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                int curr_profit=arr[j]-arr[i];
                if(curr_profit>max_profit){
                    max_profit=curr_profit;
                }
            }
        } System.out.println(max_profit);
    }
}
