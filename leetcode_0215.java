import java.util.PriorityQueue;

public class leetcode_0215 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {3, 2, 1, 5, 6, 4};
        int k1 = 2;
        System.out.println("输入: nums = [3, 2, 1, 5, 6, 4], k = " + k1);
        System.out.println("输出: " + solution.findKthLargest(nums1, k1));
        System.out.println();
        
        // 测试用例2: 有重复元素
        int[] nums2 = {3, 2, 3, 1, 2, 4, 5, 5, 6};
        int k2 = 4;
        System.out.println("输入: nums = [3, 2, 3, 1, 2, 4, 5, 5, 6], k = " + k2);
        System.out.println("输出: " + solution.findKthLargest(nums2, k2));
        System.out.println();
        
        // 测试用例3: 单元素
        int[] nums3 = {1};
        int k3 = 1;
        System.out.println("输入: nums = [1], k = " + k3);
        System.out.println("输出: " + solution.findKthLargest(nums3, k3));
    }
    
    // 提交代码
    static class Submission1 {
        public int findKthLargest(int[] nums, int k) {
            PriorityQueue<Integer> heap = new PriorityQueue<>();
            for (int num : nums) {
                heap.offer(num);
                if (heap.size() > k) heap.poll();
            }
            return heap.peek();
        }
    }
    
    // 解答
    static class Solution {
        public int findKthLargest(int[] nums, int k) {
            // 使用小顶堆
            PriorityQueue<Integer> heap = new PriorityQueue<>();
            
            for (int num : nums) {
                heap.offer(num);
                // 保持堆的大小为k
                if (heap.size() > k) heap.poll();
            }
            
            // 堆顶就是第k大的元素
            return heap.peek();
        }
    }
}