package Arrays;

public class the_3_sum {
    	public static void main(String[] args) {
			int arr[]={1,4,5,6,3};
		int target=12;
		
		boolean flag= false;
	    for(int i=0;i<arr.length;i++){
	        for(int j=i+1;j<arr.length;j++){
	            for(int k=j+1;k<arr.length;k++){
	                if(arr[i]+arr[j]+arr[k] == target){
	                    flag=true;
	                }
	                if(flag==true){
	                    System.out.println(arr[i]+" "+arr[j]+" "+arr[k]); 
	                }
	                flag=false;
	            }
	        }
	    }
		}
}
