import java.util.Arrays;
import java.util.Comparator;

public class leetcode_0179 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {10, 2};
        System.out.println("输入: [10, 2]");
        System.out.println("输出: " + solution.largestNumber(nums1));
        System.out.println();
        
        // 测试用例2: 多个数字
        int[] nums2 = {3, 30, 34, 5, 9};
        System.out.println("输入: [3, 30, 34, 5, 9]");
        System.out.println("输出: " + solution.largestNumber(nums2));
        System.out.println();
        
        // 测试用例3: 全零
        int[] nums3 = {0, 0};
        System.out.println("输入: [0, 0]");
        System.out.println("输出: " + solution.largestNumber(nums3));
    }
    
    // 提交代码
    static class Submission1 {
        public String largestNumber(int[] nums) {
            String[] strs = new String[nums.length];
            for (int i = 0; i < nums.length; i++) {
                strs[i] = String.valueOf(nums[i]);
            }
            
            Arrays.sort(strs, new Comparator<String>() {
                public int compare(String a, String b) {
                    return (b + a).compareTo(a + b);
                }
            });
            
            if (strs[0].equals("0")) return "0";
            
            StringBuilder sb = new StringBuilder();
            for (String s : strs) {
                sb.append(s);
            }
            return sb.toString();
        }
    }
    
    // 解答
    static class Solution {
        public String largestNumber(int[] nums) {
            // 将数字转换为字符串
            String[] strs = new String[nums.length];
            for (int i = 0; i < nums.length; i++) {
                strs[i] = String.valueOf(nums[i]);
            }
            
            // 自定义排序规则：比较两个字符串拼接后的结果
            Arrays.sort(strs, new Comparator<String>() {
                public int compare(String a, String b) {
                    // 比较b+a和a+b，这样可以保证大的组合排在前面
                    return (b + a).compareTo(a + b);
                }
            });
            
            // 处理全零的情况
            if (strs[0].equals("0")) return "0";
            
            // 拼接结果
            StringBuilder sb = new StringBuilder();
            for (String s : strs) {
                sb.append(s);
            }
            return sb.toString();
        }
    }
}