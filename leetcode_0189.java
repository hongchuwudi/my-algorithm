public class leetcode_0189 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {1, 2, 3, 4, 5, 6, 7};
        int k1 = 3;
        System.out.println("输入: nums = [1, 2, 3, 4, 5, 6, 7], k = 3");
        solution.rotate(nums1, k1);
        printArray(nums1);
        System.out.println();
        
        // 测试用例2: k大于数组长度
        int[] nums2 = {-1, -100, 3, 99};
        int k2 = 2;
        System.out.println("输入: nums = [-1, -100, 3, 99], k = 2");
        solution.rotate(nums2, k2);
        printArray(nums2);
        System.out.println();
        
        // 测试用例3: 空数组
        int[] nums3 = {};
        int k3 = 5;
        System.out.println("输入: nums = [], k = 5");
        solution.rotate(nums3, k3);
        printArray(nums3);
    }
    
    // 打印数组
    private static void printArray(int[] nums) {
        System.out.print("输出: [");
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i]);
            if (i < nums.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
    
    // 提交代码
    static class Submission1 {
        public void rotate(int[] nums, int k) {
            int n = nums.length;
            k %= n;
            reverse(nums, 0, n - 1);
            reverse(nums, 0, k - 1);
            reverse(nums, k, n - 1);
        }
        
        private void reverse(int[] nums, int start, int end) {
            while (start < end) {
                int temp = nums[start];
                nums[start] = nums[end];
                nums[end] = temp;
                start++;
                end--;
            }
        }
    }
    
    // 解答
    static class Solution {
        public void rotate(int[] nums, int k) {
            int n = nums.length;
            if (n == 0) return;
            // 处理k大于n的情况
            k %= n;
            
            // 三步反转法
            // 1. 反转整个数组
            reverse(nums, 0, n - 1);
            // 2. 反转前k个元素
            reverse(nums, 0, k - 1);
            // 3. 反转剩余元素
            reverse(nums, k, n - 1);
        }
        
        // 反转数组的指定范围
        private void reverse(int[] nums, int start, int end) {
            while (start < end) {
                int temp = nums[start];
                nums[start] = nums[end];
                nums[end] = temp;
                start++;
                end--;
            }
        }
    }
}