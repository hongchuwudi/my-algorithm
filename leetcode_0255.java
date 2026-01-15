import java.util.Stack;

public class leetcode_0255 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 有效的前序遍历
        int[] preorder1 = {5, 2, 1, 3, 6};
        System.out.println("输入: [5, 2, 1, 3, 6]");
        System.out.println("输出: " + solution.verifyPreorder(preorder1));
        System.out.println();
        
        // 测试用例2: 无效的前序遍历
        int[] preorder2 = {5, 2, 6, 1, 3};
        System.out.println("输入: [5, 2, 6, 1, 3]");
        System.out.println("输出: " + solution.verifyPreorder(preorder2));
    }
    
    // 提交代码
    static class Submission1 {
        public boolean verifyPreorder(int[] preorder) {
            Stack<Integer> stack = new Stack<>();
            int min = Integer.MIN_VALUE;
            for (int num : preorder) {
                if (num < min) return false;
                while (!stack.isEmpty() && num > stack.peek()) {
                    min = stack.pop();
                }
                stack.push(num);
            }
            return true;
        }
    }
    
    // 解答
    static class Solution {
        public boolean verifyPreorder(int[] preorder) {
            Stack<Integer> stack = new Stack<>();
            int min = Integer.MIN_VALUE;
            
            for (int num : preorder) {
                // 如果当前数小于最小值，说明不符合BST规则
                if (num < min) return false;
                
                // 当遇到比栈顶大的数时，弹出栈顶元素并更新最小值
                while (!stack.isEmpty() && num > stack.peek()) {
                    min = stack.pop();
                }
                
                stack.push(num);
            }
            
            return true;
        }
    }
}