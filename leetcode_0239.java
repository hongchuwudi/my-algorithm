import java.util.Deque;
import java.util.LinkedList;

public class leetcode_0239 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {1, 3, -1, -3, 5, 3, 6, 7};
        int k1 = 3;
        System.out.println("输入: nums = [1, 3, -1, -3, 5, 3, 6, 7], k = " + k1);
        printArray(solution.maxSlidingWindow(nums1, k1));
        System.out.println();
        
        // 测试用例2: 空数组
        int[] nums2 = {};
        int k2 = 0;
        System.out.println("输入: nums = [], k = " + k2);
        printArray(solution.maxSlidingWindow(nums2, k2));
        System.out.println();
        
        // 测试用例3: k=1
        int[] nums3 = {1, 2, 3, 4, 5};
        int k3 = 1;
        System.out.println("输入: nums = [1, 2, 3, 4, 5], k = " + k3);
        printArray(solution.maxSlidingWindow(nums3, k3));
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
        public int[] maxSlidingWindow(int[] nums, int k) {
            if (nums == null || nums.length == 0 || k == 0) return new int[0];
            int[] result = new int[nums.length - k + 1];
            Deque<Integer> deque = new LinkedList<>();
            
            for (int i = 0; i < nums.length; i++) {
                while (!deque.isEmpty() && deque.peek() < i - k + 1) deque.poll();
                while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) deque.pollLast();
                deque.offer(i);
                if (i >= k - 1) result[i - k + 1] = nums[deque.peek()];
            }
            
            return result;
        }
    }
    
    // 解答
    static class Solution {
        public int[] maxSlidingWindow(int[] nums, int k) {
            if (nums == null || nums.length == 0 || k == 0) return new int[0];
            int[] result = new int[nums.length - k + 1];
            // 双端队列，保存元素的索引
            Deque<Integer> deque = new LinkedList<>();
            
            for (int i = 0; i < nums.length; i++) {
                // 移除队列中超出窗口范围的元素
                while (!deque.isEmpty() && deque.peek() < i - k + 1) deque.poll();
                // 移除队列中比当前元素小的元素
                while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) deque.pollLast();
                // 将当前元素的索引加入队列
                deque.offer(i);
                // 窗口形成后，记录最大值
                if (i >= k - 1) result[i - k + 1] = nums[deque.peek()];
            }
            
            return result;
        }
    }
}