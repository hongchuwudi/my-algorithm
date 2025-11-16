import java.util.*;

public class leetcode_0140 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.wordBreak("catsanddog", Arrays.asList("cat","cats","and","sand","dog")));
    }
}

class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        List<String> result = new ArrayList<>();
        Set<String> wordSet = new HashSet<>(wordDict);
        backtrack(s, 0, wordSet, new StringBuilder(), result);
        return result;
    }
    
    private void backtrack(String s, int start, Set<String> wordSet, StringBuilder path, List<String> result) {
        if (start == s.length()) {
            result.add(path.toString().trim());
            return;
        }
        for (int i = start + 1; i <= s.length(); i++) {
            String word = s.substring(start, i);
            if (wordSet.contains(word)) {
                int len = path.length();
                path.append(word).append(" ");
                backtrack(s, i, wordSet, path, result);
                path.setLength(len);
            }
        }
    }
}
