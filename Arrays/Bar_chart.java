package Arrays;

public class Bar_chart {
    public static void pattern(int[] a) {
        // Step 1: Find the max value
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < a.length; i++) {
            if (a[i] > max) max = a[i];
        }

        // Step 2: Bar chart printing
        for (int y_axis = max; y_axis > 0; y_axis--) {
            for (int j = 0; j < a.length; j++) {
                if (a[j] >= y_axis) {
                    System.out.print("*\t");
                } else {
                    System.out.print(" \t");
                }
            }
            System.out.println(); // ✅ THIS LINE fixes the formatting!
        }
    }

    public static void main(String[] args) {
        int a[] = {3, 1, 0, 7, 5};
        pattern(a);
    }
}