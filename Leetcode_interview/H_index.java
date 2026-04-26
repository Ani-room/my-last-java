package Leetcode_interview;

public class H_index {
    public static void main(String[] args) {
        int arr[]={0,1,3,5,6};
        int h=1;  int max=0;
        while(h<=arr.length)
        {
                int count=0;
                for(int i=0;i<arr.length;i++){
                    if(arr[i]>h){
                        count++;
                    }
                }
                if(count>=max){
                    max=count;
                }
                h++;
        }
        System.out.println(max);
    }
}
