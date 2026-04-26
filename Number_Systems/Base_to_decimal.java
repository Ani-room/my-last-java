package Number_Systems;
public class Base_to_decimal {
    public static void decimal(int num, int base) {
        int result = 0;
        int power = 0;

        while (num > 0) {
            int digit = num % 10; // Get last digit
            result += digit * Math.pow(base, power); // Apply base conversion
            power++;
            num /= 10; 
        }

        System.out.println("Decimal value: " + result);
    }

    public static void main(String[] args) {
        decimal(101, 2); 
    }
}