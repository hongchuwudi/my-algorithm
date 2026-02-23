import java.util.*;

public class leetcode_0269 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        String[] words1 = {"wrt", "wrf", "er", "ett", "rftt"};
        System.out.println("输入: [\"wrt\", \"wrf\", \"er\", \"ett\", \"rftt\"]");
        System.out.println("输出: " + solution.alienOrder(words1));
        System.out.println();
        
        // 测试用例2: 包含循环
        String[] words2 = {"z", "x", "z"};
        System.out.println("输入: [\"z\", \"x\", \"z\"]");
        System.out.println("输出: " + solution.alienOrder(words2));
    }
    
    // 提交代码
    static class Submission1 {
        public String alienOrder(String[] words) {
            Map<Character, Set<Character>> graph = new HashMap<>();
            Map<Character, Integer> inDegree = new HashMap<>();
            for (String word : words) {
                for (char c : word.toCharArray()) {
                    inDegree.put(c, 0);
                }
            }
            for (int i = 0; i < words.length - 1; i++) {
                String word1 = words[i];
                String word2 = words[i + 1];
                if (word1.length() > word2.length() && word1.startsWith(word2)) return "";
                for (int j = 0; j < Math.min(word1.length(), word2.length()); j++) {
                    char c1 = word1.charAt(j);
                    char c2 = word2.charAt(j);
                    if (c1 != c2) {
                        Set<Character> set = graph.computeIfAbsent(c1, k -> new HashSet<>());
                        if (!set.contains(c2)) {
                            set.add(c2);
                            inDegree.put(c2, inDegree.get(c2) + 1);
                        }
                        break;
                    }
                }
            }
            Queue<Character> queue = new LinkedList<>();
            for (Map.Entry<Character, Integer> entry : inDegree.entrySet()) {
                if (entry.getValue() == 0) queue.offer(entry.getKey());
            }
            StringBuilder result = new StringBuilder();
            while (!queue.isEmpty()) {
                char c = queue.poll();
                result.append(c);
                if (graph.containsKey(c)) {
                    for (char neighbor : graph.get(c)) {
                        inDegree.put(neighbor, inDegree.get(neighbor) - 1);
                        if (inDegree.get(neighbor) == 0) queue.offer(neighbor);
                    }
                }
            }
            return result.length() == inDegree.size() ? result.toString() : "";
        }
    }
    
    // 解答
    static class Solution {
        public String alienOrder(String[] words) {
            // 构建图和入度表
            Map<Character, Set<Character>> graph = new HashMap<>();
            Map<Character, Integer> inDegree = new HashMap<>();
            
            // 初始化所有字符的入度为0
            for (String word : words) {
                for (char c : word.toCharArray()) {
                    inDegree.put(c, 0);
                }
            }
            
            // 构建图
            for (int i = 0; i < words.length - 1; i++) {
                String word1 = words[i];
                String word2 = words[i + 1];
                
                // 处理前缀情况，如 "abc" 和 "ab" 是无效的
                if (word1.length() > word2.length() && word1.startsWith(word2)) return "";
                
                // 比较两个单词的每个字符
                for (int j = 0; j < Math.min(word1.length(), word2.length()); j++) {
                    char c1 = word1.charAt(j);
                    char c2 = word2.charAt(j);
                    if (c1 != c2) {
                        // 添加边 c1 -> c2
                        Set<Character> set = graph.computeIfAbsent(c1, k -> new HashSet<>());
                        if (!set.contains(c2)) {
                            set.add(c2);
                            inDegree.put(c2, inDegree.get(c2) + 1);
                        }
                        break;
                    }
                }
            }
            
            // 拓扑排序
            Queue<Character> queue = new LinkedList<>();
            for (Map.Entry<Character, Integer> entry : inDegree.entrySet()) {
                if (entry.getValue() == 0) queue.offer(entry.getKey());
            }
            
            StringBuilder result = new StringBuilder();
            while (!queue.isEmpty()) {
                char c = queue.poll();
                result.append(c);
                
                // 处理邻居节点
                if (graph.containsKey(c)) {
                    for (char neighbor : graph.get(c)) {
                        inDegree.put(neighbor, inDegree.get(neighbor) - 1);
                        if (inDegree.get(neighbor) == 0) queue.offer(neighbor);
                    }
                }
            }
            
            // 检查是否所有字符都被处理（无环）
            return result.length() == inDegree.size() ? result.toString() : "";
        }
    }
}