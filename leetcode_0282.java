import java.util.ArrayList;
import java.util.List;

public class leetcode_0282 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        String num1 = "123";
        int target1 = 6;
        System.out.println("输入: num = \"123\", target = 6");
        System.out.println("输出: " + solution.addOperators(num1, target1));
        System.out.println();
        
        // 测试用例2: 包含乘法
        String num2 = "232";
        int target2 = 8;
        System.out.println("输入: num = \"232\", target = 8");
        System.out.println("输出: " + solution.addOperators(num2, target2));
    }
    
    // 提交代码
    static class Submission1 {
        public List<String> addOperators(String num, int target) {
            List<String> result = new ArrayList<>();
            backtrack(result, num, target, 0, 0, 0, "");
            return result;
        }
        
        private void backtrack(List<String> result, String num, int target, int index, long current, long previous, String path) {
            if (index == num.length()) {
                if (current == target) result.add(path);
                return;
            }
            for (int i = index; i < num.length(); i++) {
                if (i != index && num.charAt(index) == '0') break;
                long numLong = Long.parseLong(num.substring(index, i + 1));
                if (index == 0) {
                    backtrack(result, num, target, i + 1, numLong, numLong, path + numLong);
                } else {
                    backtrack(result, num, target, i + 1, current + numLong, numLong, path + "+" + numLong);
                    backtrack(result, num, target, i + 1, current - numLong, -numLong, path + "-" + numLong);
                    backtrack(result, num, target, i + 1, current - previous + previous * numLong, previous * numLong, path + "*" + numLong);
                }
            }
        }
    }
    
    // 解答
    static class Solution {
        public List<String> addOperators(String num, int target) {
            List<String> result = new ArrayList<>();
            backtrack(result, num, target, 0, 0, 0, "");
            return result;
        }
        
        private void backtrack(List<String> result, String num, int target, int index, long current, long previous, String path) {
            if (index == num.length()) {
                if (current == target) result.add(path);
                return;
            }
            
            for (int i = index; i < num.length(); i++) {
                // 跳过以0开头的数字（除了单个0）
                if (i != index && num.charAt(index) == '0') break;
                
                long numLong = Long.parseLong(num.substring(index, i + 1));
                
                if (index == 0) {
                    // 第一个数字
                    backtrack(result, num, target, i + 1, numLong, numLong, path + numLong);
                } else {
                    // 加法
                    backtrack(result, num, target, i + 1, current + numLong, numLong, path + "+" + numLong);
                    // 减法
                    backtrack(result, num, target, i + 1, current - numLong, -numLong, path + "-" + numLong);
                    // 乘法
                    backtrack(result, num, target, i + 1, current - previous + previous * numLong, previous * numLong, path + "*" + numLong);
                }
            }
        }
    }
}