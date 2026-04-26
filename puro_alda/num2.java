package puro_alda;

public class num2 {
    public static void main(String[] args) {
        int count=0;
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                for(int k=1;k<=5;k++){
                    if(i%2==0 || j%2==0 || k%2==0){
                        if((i+j+k)%5==0){
                            count++;
                        }
                    }
                }
            }
        }
        System.out.println(count);
    }
}


/*
 * 📝 Formal QSN 2: Count special triplets
Problem Statement:

Write a Java program to count how many triplets (i, j, k) exist such that:

1 ≤ i, j, k ≤ N
and (i + j + k) is divisible by 5
but at least one of them is even

Input:
Let N = 4

Output:
Print total count of such triplets.

🔍 Conditions to check inside triple nested loop:
(i + j + k) % 5 == 0 ✅

i % 2 == 0 || j % 2 == 0 || k % 2 == 0 ✅ (at least one even)
 */