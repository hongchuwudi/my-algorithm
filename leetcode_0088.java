import java.util.*;

public class leetcode_0088 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        int m = 3;
        int[] nums2 = {2, 5, 6};
        int n = 3;
        System.out.println("Test 1: nums1=[1,2,3,0,0,0], m=3, nums2=[2,5,6], n=3");
        solution.merge(nums1, m, nums2, n);
        System.out.println(Arrays.toString(nums1));
        
        // 测试用例2: nums1为空
        int[] nums3 = {0};
        int m3 = 0;
        int[] nums4 = {1};
        int n4 = 1;
        System.out.println("Test 2: nums1=[0], m=0, nums2=[1], n=1");
        solution.merge(nums3, m3, nums4, n4);
        System.out.println(Arrays.toString(nums3));
        
        // 测试用例3: nums2为空
        int[] nums5 = {1};
        int m5 = 1;
        int[] nums6 = {};
        int n6 = 0;
        System.out.println("Test 3: nums1=[1], m=1, nums2=[], n=0");
        solution.merge(nums5, m5, nums6, n6);
        System.out.println(Arrays.toString(nums5));
        
        // 测试用例4: 所有元素都在nums1
        int[] nums7 = {4, 5, 6, 0, 0, 0};
        int m7 = 3;
        int[] nums8 = {1, 2, 3};
        int n8 = 3;
        System.out.println("Test 4: nums1=[4,5,6,0,0,0], m=3, nums2=[1,2,3], n=3");
        solution.merge(nums7, m7, nums8, n8);
        System.out.println(Arrays.toString(nums7));
        
        // 测试用例5: 元素交替
        int[] nums9 = {1, 3, 5, 0, 0, 0};
        int m9 = 3;
        int[] nums10 = {2, 4, 6};
        int n10 = 3;
        System.out.println("Test 5: nums1=[1,3,5,0,0,0], m=3, nums2=[2,4,6], n=3");
        solution.merge(nums9, m9, nums10, n10);
        System.out.println(Arrays.toString(nums9));
    }
}

class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        // 从后往前合并，避免覆盖
        int i = m - 1; // nums1的最后一个有效元素
        int j = n - 1; // nums2的最后一个元素
        int k = m + n - 1; // 合并后数组的最后一个位置
        
        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) {
                nums1[k] = nums1[i];
                i--;
            } else {
                nums1[k] = nums2[j];
                j--;
            }
            k--;
        }
        
        // 处理剩余的nums2元素
        while (j >= 0) {
            nums1[k] = nums2[j];
            j--;
            k--;
        }
        
        // nums1的剩余元素已经在正确的位置，不需要处理
    }
}

// 提交答案
class Submission1 {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;
        int j = n - 1;
        int k = m + n - 1;
        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) {
                nums1[k] = nums1[i];
                i--;
            } else {
                nums1[k] = nums2[j];
                j--;
            }
            k--;
        }
        while (j >= 0) {
            nums1[k] = nums2[j];
            j--;
            k--;
        }
    }
}