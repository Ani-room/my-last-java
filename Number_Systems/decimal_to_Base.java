package Number_Systems;

public class decimal_to_Base {
    public static void decimal(int num) {
        int r=0;
        int store=0;
        while(num>0){
            r=num%2;
            store=(store*10)+r;
            num=num/2;
        }
        // System.out.print(store);
        System.out.print(reverse(store));
    }

    public static int reverse(int num) {

        int rev =0;
        int r=0;

        while (num > 0) {
            r = num % 10;
            rev = (rev * 10) + r;
            num = num / 10;
        }
        return rev;
}
    public static void main(String[] args) {
        int num=123;
        decimal(num);
    }
}
