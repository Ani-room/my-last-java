package Arrays;

import java.util.Scanner;

public class span_of_an_array {
    public static void span() {
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        Scanner sc=new Scanner(System.in);

         System.out.println("enter size");
        int size=sc.nextInt();

        int a[]=new int[size];

        //real shit
        System.out.println("enter values:");
        for(int i=0;i<a.length;i++){
            a[i]=sc.nextInt();
        }

        //max
        for(int i=0;i<a.length;i++){
            if(a[i]>max){
                max=a[i];
            }
            if(a[i]<min){
                min=a[i];
            }
        }
        int substraction=max-min;
        System.out.println("your substraction: ");
        System.out.println(substraction);
    }
    public static void main(String[] args) {
        span();
    }
}

/*
 * find max and min of array and its substractn
 */

 /*
  * public int findSpan(int[] nums) {
    // your logic
}
  */

  /*
   * public static int span(int[] a) {
    int max = Integer.MIN_VALUE;
    int min = Integer.MAX_VALUE;

    for (int i = 0; i < a.length; i++) {
        if (a[i] > max) max = a[i];
        if (a[i] < min) min = a[i];
    }

    return max - min;
}
   */