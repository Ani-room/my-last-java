package puro_alda;

public class num3 {
    
}




/*
 * ❓ Question 1: Triplet Modulo Sum
You are given an integer N.

Your task is to find how many triplets (i, j, k) are there such that:

1 ≤ i, j, k ≤ N

At least one of i, j, k is odd

The sum (i + j + k) is divisible by 7

Print the total number of such triplets.

✅ Input Format:
A single integer N (1 ≤ N ≤ 100)

💡 Constraints:
Do not print the triplets.

Just count them.

Focus on performance – use loops smartly.

📌 Sample Input:
Copy
Edit
5
📌 Sample Output:
Copy
Edit
20
❗Read the question carefully:
How to read such questions?

✅ Step 1: Highlight what to calculate
→ Number of triplets (i, j, k)

✅ Step 2: Highlight conditions
→ 1 ≤ i, j, k ≤ N → so nested loops from 1 to N
→ (i + j + k) % 7 == 0
→ at least one is odd → so i or j or k must be odd

✅ Step 3: Output
→ Print only count.
 */