package Number_Systems;

public class Base_to_Base {
    
    public static int reverse(int num) {
        int store = 0;
        while(num > 0){
            int digit = num % 10;
            store = store * 10 + digit;
            num /= 10;
        }
        return store;
    }

    public static int octalToDecimal(int num) {
        int sum = 0, power = 0;
        while(num > 0){
            int digit = num % 10;
            sum += digit * (int)Math.pow(8, power);
            power++;
            num /= 10;
        }
        return sum;
    }

    public static int decimalToBinary(int num) {
        int store = 0;
        while(num > 0){
            int digit = num % 2;
            store = store * 10 + digit;
            num /= 2;
        }
        return reverse(store); // ✅ Fixed
    }

    public static void main(String[] args) {
        int octal = 172; // Example: octal 71 → decimal 57 → binary 111001
        int decimal = octalToDecimal(octal);
        int binary = decimalToBinary(decimal);

        System.out.println("Binary of octal " + octal + " is: " + binary);
    }
}