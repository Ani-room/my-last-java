package Pepcoding_intro;

public class lcmm {
    public static void main(String[] args) {
         int store=1;
	    int a=12; int b=18;
	    int loop=Math.max(12,18);
	   for(int i=2;i<=b;i++){
	       while(a%i==0 || b%i==0){
	           store=store*i;
	           if(a%i==0){
	               a=a/i;
	           }
	           if(b%i==0){
	               b=b/i;
	           }
	       }
	   }
	   System.out.print(store);
    }
}

