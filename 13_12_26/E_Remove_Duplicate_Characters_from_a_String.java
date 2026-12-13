// package 13_12_26;

// import java.util.HashSet;
import java.util.LinkedHashSet;

public class E_Remove_Duplicate_Characters_from_a_String {
    public static void main(String[] args) {
        String str = "programming";

        // HashSet<Character> set = new HashSet<>();
        LinkedHashSet<Character> set = new LinkedHashSet<>();

        for (char ch : str.toCharArray()) {
            set.add(ch);
        }
        
        StringBuilder result = new StringBuilder();
        for (char ch : set) {
            result.append(ch);
        }
        
        System.out.println("After Removing Duplicates: " + result);
    }
}
