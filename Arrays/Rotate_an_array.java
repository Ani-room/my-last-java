package Arrays;

public class Rotate_an_array {
    public static void rotate(int arr[], int key) {
        key=key%arr.length;
        int n=arr.length;
        
        int temp=arr[n-1];
        for(int i=n-1; i>0 ;i--){
            arr[i]=arr[i-1];
        }
        arr[0]=temp;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int key=2;
        for(int i=0;i<key;i++){
        rotate(arr, 1);
        }
        for(int index : arr){
            System.out.print(index+" ");
        }
    }
}

//ime Complexity: O(n × key)

//Space Complexity: O(1)