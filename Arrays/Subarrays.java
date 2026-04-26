package Arrays;

public class Subarrays {
    public static void generateSubarrays(int[] arr) {
        int n = arr.length;

        for (int start = 0; start < n; start++) {
            for (int end = start; end < n; end++) {
                // Print subarray from 'start' to 'end'
                for (int i = start; i <= end; i++) {
                    System.out.print(arr[i] + " ");
                }
                System.out.println(); // Move to next line
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        generateSubarrays(arr);
    }
}

