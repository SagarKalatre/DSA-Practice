// package 05_12_26;

public class C_Find_Second_Smallest {
    public static void main(String[] args) {
        int[] arr = {10, 40, 23, 56, 22};

        int Smallest = Integer.MAX_VALUE;
        int secSmallest = Integer.MAX_VALUE;

        for (int a : arr) {
            if (a < Smallest) {
                secSmallest = Smallest;
                Smallest = a;
            } else if (a < secSmallest && a != Smallest) {
                secSmallest = a;
            }
        }

        System.out.println(secSmallest == Integer.MAX_VALUE ? "Second Smallest Not exist..!" : "Second Smallest is : " + secSmallest);

        // if (secSmallest == Integer.MAX_VALUE) {
        //     System.out.println("Second Smallest Not exist..!");
        // } else {
        //     System.out.println("Second Smallest is : " + secSmallest);
        // }
    }
}
