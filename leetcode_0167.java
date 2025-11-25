public class leetcode_0167 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {2, 7, 11, 15};
        int target1 = 9;
        System.out.println("输入: nums = [2, 7, 11, 15], target = 9");
        int[] result1 = solution.twoSum(nums1, target1);
        System.out.println("输出: [" + result1[0] + ", " + result1[1] + "]");
        System.out.println();
        
        // 测试用例2: 其他情况
        int[] nums2 = {2, 3, 4};
        int target2 = 6;
        System.out.println("输入: nums = [2, 3, 4], target = 6");
        int[] result2 = solution.twoSum(nums2, target2);
        System.out.println("输出: [" + result2[0] + ", " + result2[1] + "]");
        System.out.println();
        
        // 测试用例3: 负数
        int[] nums3 = {-1, 0};
        int target3 = -1;
        System.out.println("输入: nums = [-1, 0], target = -1");
        int[] result3 = solution.twoSum(nums3, target3);
        System.out.println("输出: [" + result3[0] + ", " + result3[1] + "]");
    }
    
    // 提交代码
    static class Submission1 {
        public int[] twoSum(int[] numbers, int target) {
            int left = 0, right = numbers.length - 1;
            while (left < right) {
                int sum = numbers[left] + numbers[right];
                if (sum == target) return new int[]{left + 1, right + 1};
                else if (sum < target) left++;
                else right--;
            }
            return new int[]{};
        }
    }
    
    // 解答
    static class Solution {
        public int[] twoSum(int[] numbers, int target) {
            int left = 0, right = numbers.length - 1;
            
            // 双指针法
            while (left < right) {
                int sum = numbers[left] + numbers[right];
                
                if (sum == target) return new int[]{left + 1, right + 1}; // 注意返回的是1-based索引
                else if (sum < target) left++; // 和太小，左指针右移
                else right--; // 和太大，右指针左移
            }
            
            return new int[]{}; // 理论上不会到达这里
        }
    }
}