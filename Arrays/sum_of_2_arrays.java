package Arrays;

public class sum_of_2_arrays {
    public static int sum(int[] arr, int[] arr_2) {
        int result = 0;
        for (int num : arr) {
            result += num;
        }
        for (int num : arr_2) {
            result += num;
        }
        return result;
    }   

    public static void main(String[] args) {
        int arr[] = {2, 6, 8, 9};
        int arr_2[] = {4, 7, 9, 5};
        int s = sum(arr, arr_2);
        System.out.println(s);  // Expected: 2+6+8+9+4+7+9+5 = 50
    } 
}
