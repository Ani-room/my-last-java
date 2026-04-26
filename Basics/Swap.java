package Basics;

public class Swap {
    public static void main(String[] args) {
        swap(4,8);
    }
    public static void swap(int a,int b){
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println(a+" "+b);
    }
}
