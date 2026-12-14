// package 14_12_26;

public class B_Find_the_Maximum_Sum_Subarray_of_Size_K {
    public static void main(String[] args) {
        int[] arr = { 2, 1, 5, 1, 3, 2 };
        int k = 3;

        int windowSum = 0;
        int maxSum = 0;
        int startIndex = 0;

        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        maxSum = windowSum;

        for (int i = k; i < arr.length; i++) {
            windowSum += arr[i] - arr[i - k];
            if (windowSum > maxSum) {
                maxSum = windowSum;
                startIndex = i - k + 1;
            }
        }

        if (k <= 0 || k > arr.length) {
            System.out.println("Invalid window size");
            return;
        }
        System.out.println("Maximum Sum: " + maxSum);
        System.out.print("Subarray: ");
        for (int i = startIndex; i < startIndex + k; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
