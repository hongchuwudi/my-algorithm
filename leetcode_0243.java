public class leetcode_0243 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        String[] words1 = {"practice", "makes", "perfect", "coding", "makes"};
        String word1_1 = "coding", word2_1 = "practice";
        System.out.println("输入: words = [\"practice\", \"makes\", \"perfect\", \"coding\", \"makes\"], word1 = \"" + word1_1 + "\", word2 = \"" + word2_1 + "\"");
        System.out.println("输出: " + solution.shortestDistance(words1, word1_1, word2_1));
        System.out.println();
        
        // 测试用例2: 另一个情况
        String word1_2 = "makes", word2_2 = "coding";
        System.out.println("输入: words = [\"practice\", \"makes\", \"perfect\", \"coding\", \"makes\"], word1 = \"" + word1_2 + "\", word2 = \"" + word2_2 + "\"");
        System.out.println("输出: " + solution.shortestDistance(words1, word1_2, word2_2));
    }
    
    // 提交代码
    static class Submission1 {
        public int shortestDistance(String[] words, String word1, String word2) {
            int index1 = -1, index2 = -1;
            int minDistance = Integer.MAX_VALUE;
            for (int i = 0; i < words.length; i++) {
                if (words[i].equals(word1)) index1 = i;
                else if (words[i].equals(word2)) index2 = i;
                if (index1 != -1 && index2 != -1) {
                    minDistance = Math.min(minDistance, Math.abs(index1 - index2));
                }
            }
            return minDistance;
        }
    }
    
    // 解答
    static class Solution {
        public int shortestDistance(String[] words, String word1, String word2) {
            int index1 = -1, index2 = -1;
            int minDistance = Integer.MAX_VALUE;
            
            for (int i = 0; i < words.length; i++) {
                if (words[i].equals(word1)) index1 = i;
                else if (words[i].equals(word2)) index2 = i;
                
                // 当两个单词都找到时，计算距离
                if (index1 != -1 && index2 != -1) {
                    minDistance = Math.min(minDistance, Math.abs(index1 - index2));
                }
            }
            
            return minDistance;
        }
    }
}