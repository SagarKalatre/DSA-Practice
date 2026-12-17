// package 16_12_26;

public class B_Find_Subarray_with_Given_Sum {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 7, 5};
        int target = 12;

        int start = 0;
        int sum = 0;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            while (sum > target) {
                sum -= arr[start];
                start++;
            }

            if (sum == target) {
                for (int j = start; j<= i; j++) {
                    System.out.print(arr[j] + " ");
                }
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Subarray Not Found.");
        }
    }
}
