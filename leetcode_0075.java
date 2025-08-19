import java.util.*;

public class leetcode_0075 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        int[] nums1 = {2, 0, 2, 1, 1, 0};
        System.out.println("Test 1: [2, 0, 2, 1, 1, 0]");
        solution.sortColors(nums1);
        System.out.println(Arrays.toString(nums1));
        
        // 测试用例2: 全0
        int[] nums2 = {0, 0, 0};
        System.out.println("Test 2: [0, 0, 0]");
        solution.sortColors(nums2);
        System.out.println(Arrays.toString(nums2));
        
        // 测试用例3: 全1
        int[] nums3 = {1, 1, 1};
        System.out.println("Test 3: [1, 1, 1]");
        solution.sortColors(nums3);
        System.out.println(Arrays.toString(nums3));
        
        // 测试用例4: 全2
        int[] nums4 = {2, 2, 2};
        System.out.println("Test 4: [2, 2, 2]");
        solution.sortColors(nums4);
        System.out.println(Arrays.toString(nums4));
        
        // 测试用例5: 混合
        int[] nums5 = {0, 1, 2, 0, 1, 2};
        System.out.println("Test 5: [0, 1, 2, 0, 1, 2]");
        solution.sortColors(nums5);
        System.out.println(Arrays.toString(nums5));
    }
}

class Solution {
    public void sortColors(int[] nums) {
        int low = 0;
        int mid = 0;
        int high = nums.length - 1;
        
        while (mid <= high) {
            switch (nums[mid]) {
                case 0:
                    // 交换low和mid位置的元素
                    swap(nums, low, mid);
                    low++;
                    mid++;
                    break;
                case 1:
                    // 1的位置正确，直接移动mid
                    mid++;
                    break;
                case 2:
                    // 交换mid和high位置的元素
                    swap(nums, mid, high);
                    high--;
                    // 注意这里mid不需要移动，因为交换来的元素还需要检查
                    break;
            }
        }
    }
    
    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}

// 提交答案
class Submission1 {
    public void sortColors(int[] nums) {
        int low = 0;
        int mid = 0;
        int high = nums.length - 1;
        while (mid <= high) {
            switch (nums[mid]) {
                case 0:
                    swap(nums, low, mid);
                    low++;
                    mid++;
                    break;
                case 1:
                    mid++;
                    break;
                case 2:
                    swap(nums, mid, high);
                    high--;
                    break;
            }
        }
    }
    
    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}