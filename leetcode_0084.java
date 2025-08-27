import java.util.*;

public class leetcode_0084 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        int[] heights1 = {2, 1, 5, 6, 2, 3};
        System.out.println("Test 1: [2, 1, 5, 6, 2, 3]");
        System.out.println(solution.largestRectangleArea(heights1));
        
        // 测试用例2: 空数组
        int[] heights2 = {};
        System.out.println("Test 2: []");
        System.out.println(solution.largestRectangleArea(heights2));
        
        // 测试用例3: 单个元素
        int[] heights3 = {1};
        System.out.println("Test 3: [1]");
        System.out.println(solution.largestRectangleArea(heights3));
        
        // 测试用例4: 递增序列
        int[] heights4 = {1, 2, 3, 4, 5};
        System.out.println("Test 4: [1, 2, 3, 4, 5]");
        System.out.println(solution.largestRectangleArea(heights4));
        
        // 测试用例5: 递减序列
        int[] heights5 = {5, 4, 3, 2, 1};
        System.out.println("Test 5: [5, 4, 3, 2, 1]");
        System.out.println(solution.largestRectangleArea(heights5));
    }
}

class Solution {
    public int largestRectangleArea(int[] heights) {
        if (heights == null || heights.length == 0) {
            return 0;
        }
        
        Stack<Integer> stack = new Stack<>();
        int maxArea = 0;
        int n = heights.length;
        
        for (int i = 0; i <= n; i++) {
            int currentHeight = (i == n) ? 0 : heights[i];
            
            // 当当前高度小于栈顶高度时，计算面积
            while (!stack.isEmpty() && currentHeight < heights[stack.peek()]) {
                int h = heights[stack.pop()];
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                maxArea = Math.max(maxArea, h * width);
            }
            
            stack.push(i);
        }
        
        return maxArea;
    }
}

// 提交答案
class Submission1 {
    public int largestRectangleArea(int[] heights) {
        if (heights == null || heights.length == 0) {
            return 0;
        }
        Stack<Integer> stack = new Stack<>();
        int maxArea = 0;
        int n = heights.length;
        for (int i = 0; i <= n; i++) {
            int currentHeight = (i == n) ? 0 : heights[i];
            while (!stack.isEmpty() && currentHeight < heights[stack.peek()]) {
                int h = heights[stack.pop()];
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                maxArea = Math.max(maxArea, h * width);
            }
            stack.push(i);
        }
        return maxArea;
    }
}