// package 05_12_26;

public class B_Find_Second_Highest {
    public static void main(String[] args) {
        // int[] arr = {10, 40, 23, 56, 22};
        int[] arr = {10, 10, 10};

        int Highest = Integer.MIN_VALUE;
        int secHighest = Integer.MIN_VALUE;

        for (int a : arr) {
            if (a > Highest) {
                secHighest = Highest;
                Highest = a;
            } else if (a > secHighest && a != Highest) {
                secHighest = a;
            }
        }

        if (secHighest == Integer.MIN_VALUE) {
            System.out.println("Second highest does not exist...!");
        } else {
            System.out.println("Second Highest is : " + secHighest);
        }
    }
}
