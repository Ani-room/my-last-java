package Basics;

public class leapyear {
    
    public static void leap(int a){
        if(a%100==0 && a%400==0 || a%100!=0 && a%4==0){
            System.out.println("leap");
        }
        else{
            System.out.println("not leap");
        }
    }

    public static void main(String[] args) {
        leap(2024);
    }


}
