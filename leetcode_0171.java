public class leetcode_0171 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        System.out.println("测试用例1: 基本情况");
        System.out.println("A → " + solution.titleToNumber("A"));
        System.out.println("AB → " + solution.titleToNumber("AB"));
        System.out.println("ZY → " + solution.titleToNumber("ZY"));
        System.out.println();
        
        // 测试用例2: 较大的数
        System.out.println("测试用例2: 较大的数");
        System.out.println("AAA → " + solution.titleToNumber("AAA"));
        System.out.println("ZZZ → " + solution.titleToNumber("ZZZ"));
    }
    
    // 提交代码
    static class Submission1 {
        public int titleToNumber(String columnTitle) {
            int result = 0;
            for (char c : columnTitle.toCharArray()) {
                result = result * 26 + (c - 'A' + 1);
            }
            return result;
        }
    }
    
    // 解答
    static class Solution {
        public int titleToNumber(String columnTitle) {
            int result = 0;
            
            // 遍历每个字符
            for (char c : columnTitle.toCharArray()) {
                // 计算当前位的数值，A对应1，B对应2，...，Z对应26
                int value = c - 'A' + 1;
                // 进位并加上当前值
                result = result * 26 + value;
            }
            
            return result;
        }
    }
}