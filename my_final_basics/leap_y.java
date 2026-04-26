package my_final_basics;

public class leap_y {
     public static void main(String[] args) {
        int n = 2000;
        if(n % 4 == 0 && (n % 100 != 0 || n % 400 == 0)) {
            System.out.print("leap");
        } else {
            System.out.print("not");
        }
    }
}
