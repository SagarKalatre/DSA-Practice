// package 15_12_26;

public class A_Find_the_Leaders_in_an_Array {
    public static void main(String[] args) {
        int[] arr = {16, 17, 4, 3, 5, 2};

        int maxRight = Integer.MIN_VALUE;
        System.out.print("Leaders: ");
        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] > maxRight) {
                System.out.print(arr[i] + " ");
                maxRight = arr[i];
            }
        }
    }
}
