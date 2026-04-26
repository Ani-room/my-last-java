package Basics;

public class nth_prime
{   public static boolean isprime(int n){
    int count=0;
    for(int i=1;i<=n;i++){
        if(n%i==0){
            count++;
        }
    }  return count==2;
}
	public static void main(String[] args) {
		int i=0;
		int user=5; int n=1;
		while(true){
		   n++;
		   if(isprime(n)){
		       i++;
		   }
		   if(i==user){
		       System.out.print(n); break;
		   }
		}
	}
}