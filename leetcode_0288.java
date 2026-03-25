import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class leetcode_0288 {
    public static void main(String[] args) {
        String[] dictionary = {"deer", "door", "cake", "card"};
        ValidWordAbbr obj = new ValidWordAbbr(dictionary);
        
        System.out.println("输入: dictionary = [\"deer\", \"door\", \"cake\", \"card\"]");
        System.out.println("isUnique(\"dear\"): " + obj.isUnique("dear"));
        System.out.println("isUnique(\"cart\"): " + obj.isUnique("cart"));
        System.out.println("isUnique(\"cane\"): " + obj.isUnique("cane"));
        System.out.println("isUnique(\"make\"): " + obj.isUnique("make"));
    }
    
    // 提交代码
    static class Submission1 {
        static class ValidWordAbbr {
            private Map<String, Set<String>> map;
            
            public ValidWordAbbr(String[] dictionary) {
                map = new HashMap<>();
                for (String word : dictionary) {
                    String abbr = getAbbr(word);
                    map.computeIfAbsent(abbr, k -> new HashSet<>()).add(word);
                }
            }
            
            public boolean isUnique(String word) {
                String abbr = getAbbr(word);
                Set<String> set = map.get(abbr);
                return set == null || (set.size() == 1 && set.contains(word));
            }
            
            private String getAbbr(String word) {
                if (word.length() <= 2) return word;
                return word.charAt(0) + String.valueOf(word.length() - 2) + word.charAt(word.length() - 1);
            }
        }
    }
    
    // 解答
    static class ValidWordAbbr {
        private Map<String, Set<String>> map;
        
        public ValidWordAbbr(String[] dictionary) {
            map = new HashMap<>();
            // 构建缩写到单词集合的映射
            for (String word : dictionary) {
                String abbr = getAbbr(word);
                map.computeIfAbsent(abbr, k -> new HashSet<>()).add(word);
            }
        }
        
        public boolean isUnique(String word) {
            String abbr = getAbbr(word);
            Set<String> set = map.get(abbr);
            // 如果缩写不存在，或者缩写对应的单词集合只包含当前单词，则唯一
            return set == null || (set.size() == 1 && set.contains(word));
        }
        
        private String getAbbr(String word) {
            if (word.length() <= 2) return word;
            return word.charAt(0) + String.valueOf(word.length() - 2) + word.charAt(word.length() - 1);
        }
    }
}