import java.util.*;

public class leetcode_0090 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        int[] nums1 = {1, 2, 2};
        System.out.println("Test 1: [1, 2, 2]");
        System.out.println(solution.subsetsWithDup(nums1));
        
        // 测试用例2: 无重复元素
        int[] nums2 = {0};
        System.out.println("Test 2: [0]");
        System.out.println(solution.subsetsWithDup(nums2));
        
        // 测试用例3: 空数组
        int[] nums3 = {};
        System.out.println("Test 3: []");
        System.out.println(solution.subsetsWithDup(nums3));
        
        // 测试用例4: 多个重复元素
        int[] nums4 = {1, 2, 2, 3};
        System.out.println("Test 4: [1, 2, 2, 3]");
        System.out.println(solution.subsetsWithDup(nums4));
        
        // 测试用例5: 全部重复
        int[] nums5 = {2, 2, 2};
        System.out.println("Test 5: [2, 2, 2]");
        System.out.println(solution.subsetsWithDup(nums5));
    }
}

class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        // 排序以处理重复元素
        Arrays.sort(nums);
        backtrack(result, new ArrayList<>(), nums, 0);
        return result;
    }
    
    private void backtrack(List<List<Integer>> result, List<Integer> current, int[] nums, int start) {
        result.add(new ArrayList<>(current));
        
        for (int i = start; i < nums.length; i++) {
            // 跳过重复元素
            if (i > start && nums[i] == nums[i - 1]) {
                continue;
            }
            current.add(nums[i]);
            backtrack(result, current, nums, i + 1);
            current.remove(current.size() - 1); // 回溯
        }
    }
}

// 提交答案
class Submission1 {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(result, new ArrayList<>(), nums, 0);
        return result;
    }
    
    private void backtrack(List<List<Integer>> result, List<Integer> current, int[] nums, int start) {
        result.add(new ArrayList<>(current));
        for (int i = start; i < nums.length; i++) {
            if (i > start && nums[i] == nums[i - 1]) {
                continue;
            }
            current.add(nums[i]);
            backtrack(result, current, nums, i + 1);
            current.remove(current.size() - 1);
        }
    }
}