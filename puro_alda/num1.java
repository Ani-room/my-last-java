package puro_alda;

public class num1 {
    public static void main(String[] args) {
        int count=0;
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                if((i+j)%3==0 && (i*j)%2!=0){
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}



/*
 * Problem Statement:

Write a Java program using nested loops to count how many pairs (i, j) satisfy the following condition:

For 1 ≤ i ≤ N and 1 ≤ j ≤ M, count how many times i + j is divisible by 3 but i * j is odd.

Input:
Let N = 5, M = 5 (you can hardcode this)

Output:
Print the number of valid (i, j) pairs that meet the condition.

🔍 Summary:
Use nested loops for i and j

Inside inner loop:

Check: i + j % 3 == 0

Also: i * j % 2 != 0

If both true, increase count


 */