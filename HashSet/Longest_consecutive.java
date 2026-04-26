package HashSet;

import java.util.HashSet;

public class Longest_consecutive {
    public static int calling(int[] arr) {
        HashSet<Integer> s = new HashSet<>();
        
        for (int index : arr) {
            s.add(index); // Add all elements to set
        }

        int largestNumber = 0;

        for (int idx : arr) {
            if (!s.contains(idx - 1)) { // beginner
                int begin = idx;
                int count = 1;

                while (s.contains(begin + 1)) {
                    begin++;
                    count++;
                }

                largestNumber = Math.max(largestNumber, count);
            }
        }

        return largestNumber;
    }

    public static void main(String[] args) {
        int arr[] = {10, 5, 9, 1, 11, 8, 6, 15, 3, 12, 2};
        int result = calling(arr);
        System.out.println(result); // ✅ Output: 5
    }
}

//Time Complexity: O(n)
//Space Complexity: O(n)