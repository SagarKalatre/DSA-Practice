// package 16_12_26;

public class C_Longest_Palindromic_Substring {
    public static void main(String[] args) {
        String str = "babad";

        int start = 0;
        int maxLength = 0;

        for (int i = 0; i < str.length(); i++) {
            int len1 = expand(str, i, i);
            int len2 = expand(str, i, i + 1);

            int currentLength = Math.max(len1, len2);
            if (currentLength > maxLength) {
                maxLength = currentLength;
                start = i - (currentLength - 1) / 2;
            }
        }

        String result = str.substring(start, start + maxLength);
        System.out.println(result);
    }

    public static int expand(String str, int left, int right) {

        while (left >= 0 && right < str.length()
                && str.charAt(left) == str.charAt(right)) {

            left--;
            right++;
        }

        return right - left - 1;
    }
}
