import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class leetcode_0267 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        String s1 = "aabb";
        System.out.println("输入: \"" + s1 + "\"");
        System.out.println("输出: " + solution.generatePalindromes(s1));
        System.out.println();
        
        // 测试用例2: 无法构成回文
        String s2 = "abc";
        System.out.println("输入: \"" + s2 + "\"");
        System.out.println("输出: " + solution.generatePalindromes(s2));
    }
    
    // 提交代码
    static class Submission1 {
        public List<String> generatePalindromes(String s) {
            List<String> result = new ArrayList<>();
            Map<Character, Integer> map = new HashMap<>();
            for (char c : s.toCharArray()) {
                map.put(c, map.getOrDefault(c, 0) + 1);
            }
            int odd = 0;
            char center = 0;
            StringBuilder half = new StringBuilder();
            for (Map.Entry<Character, Integer> entry : map.entrySet()) {
                char c = entry.getKey();
                int count = entry.getValue();
                if (count % 2 == 1) {
                    odd++;
                    center = c;
                }
                for (int i = 0; i < count / 2; i++) {
                    half.append(c);
                }
            }
            if (odd > 1) return result;
            permute(half.toString().toCharArray(), 0, result, center);
            return result;
        }
        
        private void permute(char[] chars, int start, List<String> result, char center) {
            if (start == chars.length) {
                String half = new String(chars);
                String reverse = new StringBuilder(half).reverse().toString();
                result.add(half + (center == 0 ? "" : center) + reverse);
                return;
            }
            for (int i = start; i < chars.length; i++) {
                if (i != start && chars[i] == chars[start]) continue;
                swap(chars, start, i);
                permute(chars, start + 1, result, center);
                swap(chars, start, i);
            }
        }
        
        private void swap(char[] chars, int i, int j) {
            char temp = chars[i];
            chars[i] = chars[j];
            chars[j] = temp;
        }
    }
    
    // 解答
    static class Solution {
        public List<String> generatePalindromes(String s) {
            List<String> result = new ArrayList<>();
            
            // 统计每个字符出现的次数
            Map<Character, Integer> map = new HashMap<>();
            for (char c : s.toCharArray()) {
                map.put(c, map.getOrDefault(c, 0) + 1);
            }
            
            // 检查是否可以构成回文
            int odd = 0;
            char center = 0;
            StringBuilder half = new StringBuilder();
            for (Map.Entry<Character, Integer> entry : map.entrySet()) {
                char c = entry.getKey();
                int count = entry.getValue();
                if (count % 2 == 1) {
                    odd++;
                    center = c;
                }
                // 构建半部分字符串
                for (int i = 0; i < count / 2; i++) {
                    half.append(c);
                }
            }
            
            // 如果出现奇数次的字符超过1个，无法构成回文
            if (odd > 1) return result;
            
            // 生成所有可能的排列
            permute(half.toString().toCharArray(), 0, result, center);
            
            return result;
        }
        
        private void permute(char[] chars, int start, List<String> result, char center) {
            if (start == chars.length) {
                String half = new String(chars);
                String reverse = new StringBuilder(half).reverse().toString();
                result.add(half + (center == 0 ? "" : center) + reverse);
                return;
            }
            
            for (int i = start; i < chars.length; i++) {
                // 跳过重复字符，避免生成重复排列
                if (i != start && chars[i] == chars[start]) continue;
                
                // 交换字符
                swap(chars, start, i);
                // 递归生成排列
                permute(chars, start + 1, result, center);
                // 回溯
                swap(chars, start, i);
            }
        }
        
        private void swap(char[] chars, int i, int j) {
            char temp = chars[i];
            chars[i] = chars[j];
            chars[j] = temp;
        }
    }
}