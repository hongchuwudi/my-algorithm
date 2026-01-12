public class leetcode_0245 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 两个单词不同
        String[] words1 = {"practice", "makes", "perfect", "coding", "makes"};
        String word1_1 = "coding", word2_1 = "practice";
        System.out.println("输入: words = [\"practice\", \"makes\", \"perfect\", \"coding\", \"makes\"], word1 = \"" + word1_1 + "\", word2 = \"" + word2_1 + "\"");
        System.out.println("输出: " + solution.shortestWordDistance(words1, word1_1, word2_1));
        System.out.println();
        
        // 测试用例2: 两个单词相同
        String[] words2 = {"practice", "makes", "perfect", "coding", "makes"};
        String word1_2 = "makes", word2_2 = "makes";
        System.out.println("输入: words = [\"practice\", \"makes\", \"perfect\", \"coding\", \"makes\"], word1 = \"" + word1_2 + "\", word2 = \"" + word2_2 + "\"");
        System.out.println("输出: " + solution.shortestWordDistance(words2, word1_2, word2_2));
    }
    
    // 提交代码
    static class Submission1 {
        public int shortestWordDistance(String[] words, String word1, String word2) {
            int index1 = -1, index2 = -1;
            int minDistance = Integer.MAX_VALUE;
            boolean same = word1.equals(word2);
            
            for (int i = 0; i < words.length; i++) {
                if (words[i].equals(word1)) {
                    if (same) {
                        index1 = index2;
                        index2 = i;
                    } else {
                        index1 = i;
                    }
                } else if (words[i].equals(word2)) {
                    index2 = i;
                }
                
                if (index1 != -1 && index2 != -1) {
                    minDistance = Math.min(minDistance, Math.abs(index1 - index2));
                }
            }
            
            return minDistance;
        }
    }
    
    // 解答
    static class Solution {
        public int shortestWordDistance(String[] words, String word1, String word2) {
            int index1 = -1, index2 = -1;
            int minDistance = Integer.MAX_VALUE;
            boolean same = word1.equals(word2);
            
            for (int i = 0; i < words.length; i++) {
                if (words[i].equals(word1)) {
                    if (same) {
                        // 当两个单词相同时，更新index1为之前的index2，index2为当前位置
                        index1 = index2;
                        index2 = i;
                    } else {
                        index1 = i;
                    }
                } else if (words[i].equals(word2)) {
                    index2 = i;
                }
                
                if (index1 != -1 && index2 != -1) {
                    minDistance = Math.min(minDistance, Math.abs(index1 - index2));
                }
            }
            
            return minDistance;
        }
    }
}