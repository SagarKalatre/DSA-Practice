// package 20_12_26;

public class C_Container_With_Most_Water {
    public static void main(String[] args) {
        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        
        int left = 0;
        int right = height.length - 1;

        int maxWater = 0;

        while (left < right) {
            int minHeight = Math.min(height[left], height[right]);
            int width = right - left;
            int area = minHeight * width;

            maxWater = Math.max(maxWater, area);
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        System.out.println("Maximum Water : " + maxWater);
    }
}
