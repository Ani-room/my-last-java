package placement;

public class gcdd {
    public static void main(String[] args) {
        int a=12; int b=18;
        
        while(a!=0){
            int r=b%a;
            b=a;
            a=r;
        }
        System.out.println(b);
    }
}
