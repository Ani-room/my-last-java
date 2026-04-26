package Arrays;

public class Reverse_an_array {
    public static void check(int arr[]) {
        int i = 0; // ✅ Start at first index
        int j = arr.length - 1; // ✅ Start at last index

        while (i < j) {
            // ✅ Swap directly inside this method
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            i++; 
            j--;
        }
    }

    public static void main(String[] args) {
        int arr[] = {1, 5, 8, 3, 7};
        check(arr);

        // ✅ Print reversed array
        for (int val : arr) {
            System.out.print(val + " ");
        }
    }
}
//Time Complexity: O(n)

//Space Complexity: O(1)