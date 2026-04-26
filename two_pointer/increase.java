package two_pointer;

public class increase {
    public static void main(String[] args) {
        int arr[] = {-10, -3, -2, 1, 4, 5};
        int n = arr.length;
        int[] res = new int[n];

        int left = 0;
        int right = n - 1;
        int idx = 0;  // for reverse order

        while (left <= right) {
            int leftSq = arr[left] * arr[left];
            int rightSq = arr[right] * arr[right];

            if (leftSq > rightSq) {
                res[idx++] = leftSq;
                left++;
            } else {
                res[idx++] = rightSq;
                right--;
            }
        }

        // Now res[] has squares in increasing order. Reverse it:
        for (int i = n - 1; i >= 0; i--) {
            System.out.print(res[i] + " ");
        }
    }
}
