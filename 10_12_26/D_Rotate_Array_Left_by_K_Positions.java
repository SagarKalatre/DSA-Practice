import java.util.Arrays;

public class D_Rotate_Array_Left_by_K_Positions {

    public static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;
        int n = arr.length;

        k = k % n;

        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
        reverse(arr, 0, n - 1);
        
        System.out.println(Arrays.toString(arr));

        // 1
        // int[] temp = new int[n];
        // for (int i = 0; i < arr.length; i++) {
        //     temp[i] = arr[(i + k) % n];
        // }
        // System.out.println(Arrays.toString(temp));
        
        
        // 2
        // for (int step = 0; step < k; step++) {
        //     int last = arr[n - 1];

        //     for (int i = n - 1; i > 0; i--) {
        //         arr[i] = arr[i - 1];
        //     }
        //     arr[0] = last;
        // }
        // System.out.println(Arrays.toString(arr));

    }
}
