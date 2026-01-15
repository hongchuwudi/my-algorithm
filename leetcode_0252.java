import java.util.Arrays;
import java.util.Comparator;

public class leetcode_0252 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 可以参加所有会议
        int[][] intervals1 = {{0, 30}, {5, 10}, {15, 20}};
        System.out.println("输入: [[0,30],[5,10],[15,20]]");
        System.out.println("输出: " + solution.canAttendMeetings(intervals1));
        System.out.println();
        
        // 测试用例2: 可以参加所有会议
        int[][] intervals2 = {{7, 10}, {2, 4}};
        System.out.println("输入: [[7,10],[2,4]]");
        System.out.println("输出: " + solution.canAttendMeetings(intervals2));
    }
    
    // 提交代码
    static class Submission1 {
        public boolean canAttendMeetings(int[][] intervals) {
            Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
            for (int i = 1; i < intervals.length; i++) {
                if (intervals[i][0] < intervals[i-1][1]) return false;
            }
            return true;
        }
    }
    
    // 解答
    static class Solution {
        public boolean canAttendMeetings(int[][] intervals) {
            // 按照会议开始时间排序
            Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
            
            // 检查是否有重叠
            for (int i = 1; i < intervals.length; i++) {
                if (intervals[i][0] < intervals[i-1][1]) return false;
            }
            
            return true;
        }
    }
}