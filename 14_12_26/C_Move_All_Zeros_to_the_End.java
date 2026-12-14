// package 14_12_26;

// import java.util.Arrays;

public class C_Move_All_Zeros_to_the_End {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12};
        
        int j = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i]  != 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }

        System.out.println("Array after moving zeros:");
        for (int num : arr) {
            System.out.print(num + " ");
        }


        // int position = 0;

        // for (int i = 0; i < arr.length; i++) {
        //     if (arr[i] != 0) {
        //         arr[position] = arr[i];
        //         position++;
        //     }
        // }

        // for (int i = position; i < arr.length; i++) {
        //     arr[i] = 0;
        // }
        // System.out.println("After Moving Zeros:");
        // System.out.println(Arrays.toString(arr));
    }
}
