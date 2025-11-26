public class leetcode_0168 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        System.out.println("测试用例1: 基本情况");
        System.out.println("1 → " + solution.convertToTitle(1));
        System.out.println("26 → " + solution.convertToTitle(26));
        System.out.println("27 → " + solution.convertToTitle(27));
        System.out.println("52 → " + solution.convertToTitle(52));
        System.out.println();
        
        // 测试用例2: 较大的数
        System.out.println("测试用例2: 较大的数");
        System.out.println("701 → " + solution.convertToTitle(701));
        System.out.println("28 → " + solution.convertToTitle(28));
        System.out.println("1000 → " + solution.convertToTitle(1000));
    }
    
    // 提交代码
    static class Submission1 {
        public String convertToTitle(int columnNumber) {
            StringBuilder sb = new StringBuilder();
            while (columnNumber > 0) {
                columnNumber--;
                sb.append((char) ('A' + columnNumber % 26));
                columnNumber /= 26;
            }
            return sb.reverse().toString();
        }
    }
    
    // 解答
    static class Solution {
        public String convertToTitle(int columnNumber) {
            StringBuilder sb = new StringBuilder();
            
            while (columnNumber > 0) {
                // 减1是因为Excel列号是从1开始的，而我们的计算是从0开始的
                columnNumber--;
                // 计算当前位的字符
                sb.append((char) ('A' + columnNumber % 26));
                // 处理下一位
                columnNumber /= 26;
            }
            
            // 反转结果，因为我们是从低位开始构建的
            return sb.reverse().toString();
        }
    }
}