// package 14_12_26;

public class E_Find_the_Second_Largest_Element_in_an_Array {
    public static void main(String[] args) {
        // int[] arr = {10, 5, 20, 8, 20, 15};
        int[] arr = {10, 10, 5, 20, 20};

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num < largest) {
                secondLargest = num;
            }
        }
        System.out.println("Second Largest: " + secondLargest);
    }
}
