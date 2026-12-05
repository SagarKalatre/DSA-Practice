// package 05_12_26;

public class D_Find_Missing_Number {
    public static void main(String[] args) {
        // int[] arr = {1, 2, 4, 5};
        // int[] arr = {2, 3, 4, 5, 6};
        int[] arr = {1, 2, 3, 4};

        int n = arr.length + 1;
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;

        for (int a : arr) {
            actualSum += a;
        }

        int missing = expectedSum - actualSum;
        System.out.println("Missing Number is : " + missing);

    }
}
