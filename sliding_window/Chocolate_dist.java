package sliding_window;

public class Chocolate_dist {
    public static void calling(int[] arr,int m) {
        int min=arr[0]; int max=arr[0]; 
        
        for(int i=0;i<arr.length;i++){
            max=Math.max(max,arr[i]);
            min=Math.min(min,arr[i]);
        }
        for(int i=1;i<i+m;i++){

        }
    }
    public static void main(String[] args) {
        int arr[]={7, 3, 2, 4, 9, 12, 56};
        int m=3;
    }
}
