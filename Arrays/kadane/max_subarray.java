package Arrays.kadane;

public class max_subarray {
    public static void main(String[] args) {
        int arr[]={-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int maxsum=Integer.MIN_VALUE;
        int currsum=0;
        for(int i=0;i<arr.length;i++){
            currsum=currsum+arr[i];
            if(currsum>maxsum){
                maxsum=currsum;
            }
            else if(currsum<0){
                currsum=0;
            }
        }
        System.out.println(maxsum);
    }
}

/*
 * maximum sum subarray"

"largest sum of contiguous elements"

"find the maximum profit / maximum gain streak"

"best streak / maximum segment sum"

"subarray with maximum sum in an array of +ve/-ve numbers"

"maximum sub-rectangle in a 2D matrix" (→ 2D Kadane’s extension)

keywords
contiguous
 */