import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class leetcode_0244 {
    public static void main(String[] args) {
        String[] words = {"practice", "makes", "perfect", "coding", "makes"};
        WordDistance wordDistance = new WordDistance(words);
        
        System.out.println("输入: words = [\"practice\", \"makes\", \"perfect\", \"coding\", \"makes\"]");
        System.out.println("word1 = \"coding\", word2 = \"practice\": " + wordDistance.shortest("coding", "practice"));
        System.out.println("word1 = \"makes\", word2 = \"coding\": " + wordDistance.shortest("makes", "coding"));
    }
    
    // 提交代码
    static class Submission1 {
        static class WordDistance {
            private Map<String, List<Integer>> map;
            
            public WordDistance(String[] words) {
                map = new HashMap<>();
                for (int i = 0; i < words.length; i++) {
                    map.computeIfAbsent(words[i], k -> new ArrayList<>()).add(i);
                }
            }
            
            public int shortest(String word1, String word2) {
                List<Integer> list1 = map.get(word1);
                List<Integer> list2 = map.get(word2);
                int minDistance = Integer.MAX_VALUE;
                int i = 0, j = 0;
                while (i < list1.size() && j < list2.size()) {
                    int index1 = list1.get(i);
                    int index2 = list2.get(j);
                    minDistance = Math.min(minDistance, Math.abs(index1 - index2));
                    if (index1 < index2) i++;
                    else j++;
                }
                return minDistance;
            }
        }
    }
    
    // 解答
    static class WordDistance {
        private Map<String, List<Integer>> map;
        
        public WordDistance(String[] words) {
            map = new HashMap<>();
            // 预处理，存储每个单词的所有位置
            for (int i = 0; i < words.length; i++) {
                map.computeIfAbsent(words[i], k -> new ArrayList<>()).add(i);
            }
        }
        
        public int shortest(String word1, String word2) {
            List<Integer> list1 = map.get(word1);
            List<Integer> list2 = map.get(word2);
            int minDistance = Integer.MAX_VALUE;
            int i = 0, j = 0;
            
            // 双指针遍历两个列表，寻找最小距离
            while (i < list1.size() && j < list2.size()) {
                int index1 = list1.get(i);
                int index2 = list2.get(j);
                minDistance = Math.min(minDistance, Math.abs(index1 - index2));
                if (index1 < index2) i++;
                else j++;
            }
            
            return minDistance;
        }
    }
}