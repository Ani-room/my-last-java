package Pepcoding_intro;

public class Digits_of_a {

    public static void isDigits(int n) {
        int temp = n;
        int digits = 0;

        // Count total digits
        while (temp > 0) {
            digits++;
            temp = temp / 10;
        }

        // Extract each digit from left to right
        for (int i = digits - 1; i >= 0; i--) {
            int div = (int) Math.pow(10, i);
            int d = n / div;
            System.out.println(d);
            n = n % div;
        }
    }

    public static void main(String[] args) {
        isDigits(1234);  // Output will be 1 2 3 4
    }
}





// public class SplitDigits {
//     public static void main(String[] args) {
//         int number = 1234;
//         String str = Integer.toString(number);

//         for(int i = 0; i < str.length(); i++) {
//             System.out.println(str.charAt(i));
//         }
//     }
// }

// tc=sc= O(n)



