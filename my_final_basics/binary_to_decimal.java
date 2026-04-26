package my_final_basics;

public class binary_to_decimal {
    public static void main(String[] args) {
        int n=101;
        int sum=0;
        int power=0;
        while(n>0 ){
            int alda= n%10;
            sum=sum+ alda * (int)Math.pow(2,power);
            n=n/10; power++;
        }
        System.out.println(sum);
    }
}
