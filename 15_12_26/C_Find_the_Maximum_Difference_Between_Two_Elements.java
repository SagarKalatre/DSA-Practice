// package 15_12_26;

public class C_Find_the_Maximum_Difference_Between_Two_Elements {
    public static void main(String[] args) {
        int[] arr = {2, 3, 10, 6, 4, 8, 1};

        int minElement = arr[0];
        int maxDifferene = Integer.MIN_VALUE;

        for (int i = 1; i < arr.length; i++) {
            int different = arr[i] - minElement;

            if (different > maxDifferene) {
                maxDifferene = different;
            }

            if (arr[i] < minElement) {
                minElement = arr[i];
            }
        }
        System.out.println("Maximum Difference: " + maxDifferene);

    }
}
