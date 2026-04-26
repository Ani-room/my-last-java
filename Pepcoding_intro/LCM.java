package Pepcoding_intro;

public class LCM {

    public static int isGCD(int a, int b) { // GCD function (Euclidean Algorithm)
        while (b != 0) { 
            int r = a % b;   
            a = b;
            b = r;
        }
        return a; // Return GCD instead of printing
    }

    public static void isLCM(int a, int b) { // LCM function
        int gcd = isGCD(a, b); // Get GCD first
        int lcm = (a * b) / gcd; // Use LCM formula
        System.out.println("LCM: " + lcm);
    }

    public static void main(String[] args) {
        isLCM(36, 24); // Output: LCM: 72
    }
}

//tc O(log(min(a, b)))  sc O(1)