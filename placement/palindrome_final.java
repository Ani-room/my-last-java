package placement;

public class palindrome_final {
    public static void main(String[] args) {
        int n=-121;
        int new_number=n;
        int rev=0;
        while(new_number>0){
            int r=new_number%10;
            rev=(rev*10)+r;
            new_number=new_number/10;
        }

        System.out.println(rev);
        if(n==rev){
            System.out.println("palin");
        }
        else{
            System.out.println("not palin");
        }
    }
}
