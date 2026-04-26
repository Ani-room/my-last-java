package Pepcoding_intro;

public class Prime_Factor {
    public static void isFactors(int n) {
        
            for(int i=2;i<=n;i++){
               while(n%i==0){
                //n=n/i;
                System.out.print(i+" ");
                n=n/i;
               }
        }
    }   
    public static void main(String[] args) {
        isFactors(1440);
    }
}
// Time Complexity = O(√n)  sc=  O(1)