public class leetcode_0238 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {1, 2, 3, 4};
        System.out.println("输入: [1, 2, 3, 4]");
        printArray(solution.productExceptSelf(nums1));
        System.out.println();
        
        // 测试用例2: 包含0的情况
        int[] nums2 = {0, 1, 2, 3};
        System.out.println("输入: [0, 1, 2, 3]");
        printArray(solution.productExceptSelf(nums2));
        System.out.println();
        
        // 测试用例3: 包含多个0的情况
        int[] nums3 = {0, 0, 1, 2};
        System.out.println("输入: [0, 0, 1, 2]");
        printArray(solution.productExceptSelf(nums3));
    }
    
    static void printArray(int[] arr) {
        System.out.print("输出: [");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
    
    // 提交代码
    static class Submission1 {
        public int[] productExceptSelf(int[] nums) {
            int n = nums.length;
            int[] result = new int[n];
            
            int left = 1;
            for (int i = 0; i < n; i++) {
                result[i] = left;
                left *= nums[i];
            }
            
            int right = 1;
            for (int i = n - 1; i >= 0; i--) {
                result[i] *= right;
                right *= nums[i];
            }
            
            return result;
        }
    }
    
    // 解答
    static class Solution {
        public int[] productExceptSelf(int[] nums) {
            int n = nums.length;
            int[] result = new int[n];
            
            // 计算左侧乘积
            int left = 1;
            for (int i = 0; i < n; i++) {
                result[i] = left;
                left *= nums[i];
            }
            
            // 计算右侧乘积并与左侧乘积相乘
            int right = 1;
            for (int i = n - 1; i >= 0; i--) {
                result[i] *= right;
                right *= nums[i];
            }
            
            return result;
        }
    }
}