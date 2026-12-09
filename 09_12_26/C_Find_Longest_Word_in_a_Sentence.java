// package 09_12_26;



public class C_Find_Longest_Word_in_a_Sentence {
    public static void main(String[] args) {
        String str = "Java is a powerful programming language";
        String[] words = str.split(" ");

        int maxLength = 0;
        String maxWord = "";

        for (String word : words) {
            if (word.length() > maxLength) {
                maxLength = word.length();
                maxWord = word;
            }
        }
        System.out.println("Longest Word : " + maxWord);
        System.out.println("Length : " + maxLength);
        
    }
}
