package placement;

public class perfect_number {
    public static void main(String[] args) {
        
        int num=28;
        int sum=0;
        for(int i=1;i<=num/2;i++){
            if(num%i==0){
                sum=sum+i;
            }
        }
        if(num==sum){
            System.out.println("yes perfect number");
        }
        else{
            System.out.println("not perfect number");
        }
    }
}




/*
 * 28 → 1+2+4+7+14 = 28
 */