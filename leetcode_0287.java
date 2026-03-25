public class leetcode_0287 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {1, 3, 4, 2, 2};
        System.out.println("输入: [1, 3, 4, 2, 2]");
        System.out.println("输出: " + solution.findDuplicate(nums1));
        System.out.println();
        
        // 测试用例2: 边界情况
        int[] nums2 = {3, 1, 3, 4, 2};
        System.out.println("输入: [3, 1, 3, 4, 2]");
        System.out.println("输出: " + solution.findDuplicate(nums2));
    }
    
    // 提交代码
    static class Submission1 {
        public int findDuplicate(int[] nums) {
            int slow = nums[0], fast = nums[nums[0]];
            while (slow != fast) {
                slow = nums[slow];
                fast = nums[nums[fast]];
            }
            fast = 0;
            while (slow != fast) {
                slow = nums[slow];
                fast = nums[fast];
            }
            return slow;
        }
    }
    
    // 解答
    static class Solution {
        public int findDuplicate(int[] nums) {
            // 快慢指针法，类似链表找环
            int slow = nums[0], fast = nums[nums[0]];
            while (slow != fast) {
                slow = nums[slow];
                fast = nums[nums[fast]];
            }
            // 找到环的入口
            fast = 0;
            while (slow != fast) {
                slow = nums[slow];
                fast = nums[fast];
            }
            return slow;
        }
    }
}