import java.util.Arrays;

public class leetcode_0164 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {3, 6, 9, 1};
        System.out.println("输入: [3, 6, 9, 1]");
        System.out.println("输出: " + solution.maximumGap(nums1));
        System.out.println();
        
        // 测试用例2: 空数组或单元素数组
        int[] nums2 = {10};
        System.out.println("输入: [10]");
        System.out.println("输出: " + solution.maximumGap(nums2));
        System.out.println();
        
        // 测试用例3: 有序数组
        int[] nums3 = {1, 2, 3, 4, 5};
        System.out.println("输入: [1, 2, 3, 4, 5]");
        System.out.println("输出: " + solution.maximumGap(nums3));
        System.out.println();
        
        // 测试用例4: 重复元素
        int[] nums4 = {1, 1, 1, 1};
        System.out.println("输入: [1, 1, 1, 1]");
        System.out.println("输出: " + solution.maximumGap(nums4));
    }
    
    // 提交代码
    static class Submission1 {
        public int maximumGap(int[] nums) {
            if (nums == null || nums.length < 2) return 0;
            
            int n = nums.length;
            int min = nums[0], max = nums[0];
            for (int num : nums) {
                min = Math.min(min, num);
                max = Math.max(max, num);
            }
            
            if (min == max) return 0;
            
            int bucketSize = (int) Math.ceil((double) (max - min) / (n - 1));
            int bucketNum = (max - min) / bucketSize + 1;
            
            int[] minBucket = new int[bucketNum];
            int[] maxBucket = new int[bucketNum];
            Arrays.fill(minBucket, Integer.MAX_VALUE);
            Arrays.fill(maxBucket, Integer.MIN_VALUE);
            
            for (int num : nums) {
                int index = (num - min) / bucketSize;
                minBucket[index] = Math.min(minBucket[index], num);
                maxBucket[index] = Math.max(maxBucket[index], num);
            }
            
            int maxGap = 0, prevMax = maxBucket[0];
            for (int i = 1; i < bucketNum; i++) {
                if (minBucket[i] != Integer.MAX_VALUE) {
                    maxGap = Math.max(maxGap, minBucket[i] - prevMax);
                    prevMax = maxBucket[i];
                }
            }
            
            return maxGap;
        }
    }
    
    // 解答
    static class Solution {
        public int maximumGap(int[] nums) {
            if (nums == null || nums.length < 2) return 0;
            
            int n = nums.length;
            // 找出数组中的最小值和最大值
            int min = nums[0], max = nums[0];
            for (int num : nums) {
                min = Math.min(min, num);
                max = Math.max(max, num);
            }
            
            // 如果所有元素相同，返回0
            if (min == max) return 0;
            
            // 计算桶的大小和数量
            int bucketSize = (int) Math.ceil((double) (max - min) / (n - 1));
            int bucketNum = (max - min) / bucketSize + 1;
            
            // 初始化桶，记录每个桶的最小值和最大值
            int[] minBucket = new int[bucketNum];
            int[] maxBucket = new int[bucketNum];
            Arrays.fill(minBucket, Integer.MAX_VALUE);
            Arrays.fill(maxBucket, Integer.MIN_VALUE);
            
            // 将元素放入对应的桶中
            for (int num : nums) {
                int index = (num - min) / bucketSize;
                minBucket[index] = Math.min(minBucket[index], num);
                maxBucket[index] = Math.max(maxBucket[index], num);
            }
            
            // 计算最大间距
            int maxGap = 0, prevMax = maxBucket[0];
            for (int i = 1; i < bucketNum; i++) {
                if (minBucket[i] != Integer.MAX_VALUE) {
                    maxGap = Math.max(maxGap, minBucket[i] - prevMax);
                    prevMax = maxBucket[i];
                }
            }
            
            return maxGap;
        }
    }
}