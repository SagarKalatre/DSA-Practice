// package 09_12_26;

public class E_Maximum_Sum_Subarray_of_Size_K {
    public static void main(String[] args) {
        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;

        int windowSum = 0;
        int maxSum = 0;

        for (int i = 0 ; i < k; i++) {
            windowSum += arr[i];
        }

        maxSum = windowSum;
        for (int i = k; i < arr.length; i++) {
            windowSum = windowSum + arr[i] - arr[i - k];
            maxSum = Math.max(maxSum, windowSum);
        }
        System.out.println(maxSum);
    }
}
