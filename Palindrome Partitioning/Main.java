import java.util.*;

public class Main {
    static List<List<String>> result = new ArrayList<>();

    public static void main(String[] args) {
        String s = "aab";
        result.clear();
        backtrack(s, 0, new ArrayList<>());
        System.out.println(result);
    }

    static void backtrack(String s, int start, List<String> current) {
        if (start == s.length()) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int end = start + 1; end <= s.length(); end++) {
            String sub = s.substring(start, end);
            if (isPalindrome(sub)) {
                current.add(sub);
                backtrack(s, end, current);
                current.remove(current.size() - 1);
            }
        }
    }

    static boolean isPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while (l < r) {
            if (s.charAt(l++) != s.charAt(r--)) return false;
        }
        return true;
    }
}