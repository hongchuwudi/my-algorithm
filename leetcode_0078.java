import java.util.*;

public class leetcode_0078 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        int[] nums1 = {1, 2, 3};
        System.out.println("Test 1: [1, 2, 3]");
        System.out.println(solution.subsets(nums1));
        
        // 测试用例2: 单个元素
        int[] nums2 = {0};
        System.out.println("Test 2: [0]");
        System.out.println(solution.subsets(nums2));
        
        // 测试用例3: 空数组
        int[] nums3 = {};
        System.out.println("Test 3: []");
        System.out.println(solution.subsets(nums3));
        
        // 测试用例4: 两个元素
        int[] nums4 = {1, 2};
        System.out.println("Test 4: [1, 2]");
        System.out.println(solution.subsets(nums4));
        
        // 测试用例5: 四个元素
        int[] nums5 = {1, 2, 3, 4};
        System.out.println("Test 5: [1, 2, 3, 4]");
        System.out.println(solution.subsets(nums5));
    }
}

class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(result, new ArrayList<>(), nums, 0);
        return result;
    }
    
    private void backtrack(List<List<Integer>> result, List<Integer> current, int[] nums, int start) {
        // 每次递归都添加当前组合
        result.add(new ArrayList<>(current));
        
        // 从start开始，避免重复
        for (int i = start; i < nums.length; i++) {
            current.add(nums[i]);
            backtrack(result, current, nums, i + 1);
            current.remove(current.size() - 1); // 回溯
        }
    }
}

// 提交答案
class Submission1 {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(result, new ArrayList<>(), nums, 0);
        return result;
    }
    
    private void backtrack(List<List<Integer>> result, List<Integer> current, int[] nums, int start) {
        result.add(new ArrayList<>(current));
        for (int i = start; i < nums.length; i++) {
            current.add(nums[i]);
            backtrack(result, current, nums, i + 1);
            current.remove(current.size() - 1);
        }
    }
}