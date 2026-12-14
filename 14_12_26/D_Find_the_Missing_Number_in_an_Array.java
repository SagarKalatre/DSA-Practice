// package 14_12_26;

public class D_Find_the_Missing_Number_in_an_Array {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5, 6};
        int n = 6;

        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;
        for (int num : arr) {
            actualSum += num;
        }
        int missingNumber = expectedSum - actualSum;
        System.out.println(missingNumber);
    }
}
