package Functions;

public class Repeatation {
    public static void repeat(int num, int d) {
        int count=0;
         int r=0;
        while(num>0){
            r=num%10;
            num=num/10;

            if(r==d){
                count++;
            }
        }
        System.out.println(count);
    }

   public static void main(String[] args) {
    int num = 998764983;

    for (int d = 0; d <= 9; d++) {
        System.out.print("Number of " + d + "s = ");
        repeat(num, d);
    }
}
}
